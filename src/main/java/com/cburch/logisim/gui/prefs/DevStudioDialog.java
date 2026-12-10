/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim.gui.prefs;

import static com.cburch.logisim.gui.Strings.S;

import com.cburch.logisim.Main;
import com.cburch.logisim.prefs.AppPreferences;
import com.cburch.logisim.proj.Projects;
import com.cburch.logisim.util.LocaleManager;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.prefs.BackingStoreException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.AbstractTableModel;

/** Developer Mode Studio: Live In-App Translation Editor, New Language Creator, GitHub Export & Performance Tools. */
public final class DevStudioDialog extends JDialog {
  private static final long serialVersionUID = 1L;
  private static DevStudioDialog instance = null;

  private final List<EntryRow> allRows = new ArrayList<>();
  private final List<EntryRow> filteredRows = new ArrayList<>();
  private final TranslationTableModel tableModel = new TranslationTableModel();
  private final JComboBox<String> moduleFilter = new JComboBox<>();
  private final JTextField searchField = new JTextField(18);
  private final JLabel langCodeLabel = new JLabel();
  private final JCheckBox liveApplyCheck = new JCheckBox(S.get("devLiveApply"), true);
  private String targetLangCode;

  // Performance tab
  private final JProgressBar memoryBar = new JProgressBar(0, 100);
  private final JLabel memoryLabel = new JLabel();
  private final JLabel threadsLabel = new JLabel();
  private final JLabel projectsLabel = new JLabel();
  private final JLabel envLabel = new JLabel();
  private final Timer perfTimer;

  private static final class EntryRow {
    final String module;
    final String key;
    final String english;
    String value;

    EntryRow(String module, String key, String english, String value) {
      this.module = module;
      this.key = key;
      this.english = english;
      this.value = value;
    }
  }

  private final class TranslationTableModel extends AbstractTableModel {
    private static final long serialVersionUID = 1L;
    private final String[] cols = {
      S.get("devColModule"),
      S.get("devColKey"),
      S.get("devColEnglish"),
      S.get("devColTranslation")
    };

    @Override
    public int getRowCount() {
      return filteredRows.size();
    }

    @Override
    public int getColumnCount() {
      return cols.length;
    }

    @Override
    public String getColumnName(int column) {
      return cols[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
      return columnIndex == 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
      final var row = filteredRows.get(rowIndex);
      return switch (columnIndex) {
        case 0 -> row.module;
        case 1 -> row.key;
        case 2 -> row.english;
        case 3 -> row.value;
        default -> "";
      };
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
      if (columnIndex != 3) return;
      final var row = filteredRows.get(rowIndex);
      final var newVal = aValue == null ? "" : aValue.toString();
      row.value = newVal;
      LocaleManager.setRuntimeOverride(row.module, row.key, newVal);
      fireTableCellUpdated(rowIndex, columnIndex);
      if (liveApplyCheck.isSelected()) {
        LocaleManager.refreshLocale();
      }
    }
  }

  private DevStudioDialog(Component parent) {
    super((java.awt.Frame) null, S.get("devStudioTitle"), false);
    this.targetLangCode = LocaleManager.getLocale().getLanguage();
    if (this.targetLangCode == null || this.targetLangCode.isBlank()) {
      this.targetLangCode = "km";
    }

    setPreferredSize(new Dimension(920, 620));
    final var tabs = new JTabbedPane();
    tabs.addTab(S.get("devTabTranslations"), buildTranslationPanel());
    tabs.addTab(S.get("devTabPerformance"), buildPerformancePanel());

    setContentPane(tabs);
    pack();
    setLocationRelativeTo(parent);

    perfTimer = new Timer(1000, e -> refreshPerfStats());
    addWindowListener(
        new WindowAdapter() {
          @Override
          public void windowClosing(WindowEvent e) {
            perfTimer.stop();
          }
        });
    perfTimer.start();
    refreshPerfStats();
  }

  public static void showStudio(Component parent) {
    if (instance == null) {
      instance = new DevStudioDialog(parent);
    } else {
      instance.reloadAllStrings(false);
      instance.setLocationRelativeTo(parent);
    }
    if (!instance.perfTimer.isRunning()) {
      instance.perfTimer.start();
    }
    instance.refreshPerfStats();
    instance.setVisible(true);
    instance.toFront();
  }

  private JPanel buildTranslationPanel() {
    final var panel = new JPanel(new BorderLayout(8, 8));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    // Top toolbar
    final var topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
    langCodeLabel.setFont(langCodeLabel.getFont().deriveFont(Font.BOLD));
    updateLangLabel();

    final var newLangBtn = new JButton(S.get("devNewLanguageBtn"));
    newLangBtn.addActionListener(e -> createNewLanguage());

    moduleFilter.addItem("ALL");
    loadModulesIntoData();
    moduleFilter.addActionListener(e -> applyFilter());

    searchField
        .getDocument()
        .addDocumentListener(
            new DocumentListener() {
              @Override
              public void insertUpdate(DocumentEvent e) {
                applyFilter();
              }

              @Override
              public void removeUpdate(DocumentEvent e) {
                applyFilter();
              }

              @Override
              public void changedUpdate(DocumentEvent e) {
                applyFilter();
              }
            });

    topBar.add(langCodeLabel);
    topBar.add(newLangBtn);
    topBar.add(new JLabel(" | " + S.get("devFilterModule")));
    topBar.add(moduleFilter);
    topBar.add(new JLabel(S.get("devSearchLabel")));
    topBar.add(searchField);
    panel.add(topBar, BorderLayout.NORTH);

    // Table
    final var table = new JTable(tableModel);
    table.setRowHeight(26);
    table.getColumnModel().getColumn(0).setPreferredWidth(70);
    table.getColumnModel().getColumn(1).setPreferredWidth(180);
    table.getColumnModel().getColumn(2).setPreferredWidth(260);
    table.getColumnModel().getColumn(3).setPreferredWidth(320);
    table.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
    panel.add(new JScrollPane(table), BorderLayout.CENTER);

    // Bottom action bar
    final var bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
    final var applyBtn = new JButton(S.get("devApplyNowBtn"));
    applyBtn.addActionListener(
        e -> {
          LocaleManager.refreshLocale();
          Main.applyFontToOpenWindows(
              AppPreferences.APP_FONT.get(), AppPreferences.getEffectiveUiFontSize());
        });

    final var exportBtn = new JButton(S.get("devExportGithubBtn"));
    exportBtn.addActionListener(e -> exportForGithub());

    bottomBar.add(liveApplyCheck);
    bottomBar.add(applyBtn);
    bottomBar.add(exportBtn);
    panel.add(bottomBar, BorderLayout.SOUTH);

    applyFilter();
    return panel;
  }

  private JPanel buildPerformancePanel() {
    final var panel = new JPanel(new BorderLayout(12, 12));
    panel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

    final var statsBox = new JPanel();
    statsBox.setLayout(new BoxLayout(statsBox, BoxLayout.Y_AXIS));
    statsBox.setBorder(BorderFactory.createTitledBorder(S.get("devPerfTelemetryTitle")));

    memoryBar.setStringPainted(true);
    memoryBar.setPreferredSize(new Dimension(400, 24));
    memoryBar.setAlignmentX(Component.LEFT_ALIGNMENT);
    memoryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
    threadsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
    projectsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
    envLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

    statsBox.add(memoryLabel);
    statsBox.add(Box.createVerticalStrut(6));
    statsBox.add(memoryBar);
    statsBox.add(Box.createVerticalStrut(10));
    statsBox.add(threadsLabel);
    statsBox.add(Box.createVerticalStrut(6));
    statsBox.add(projectsLabel);
    statsBox.add(Box.createVerticalStrut(6));
    statsBox.add(envLabel);

    panel.add(statsBox, BorderLayout.NORTH);

    // Actions & Tuning
    final var tuningBox = new JPanel(new GridLayout(0, 2, 12, 10));
    tuningBox.setBorder(BorderFactory.createTitledBorder(S.get("devPerfActionsTitle")));

    final var gcBtn = new JButton(S.get("devRunGcBtn"));
    gcBtn.addActionListener(
        e -> {
          System.gc();
          refreshPerfStats();
        });

    final var refreshUiBtn = new JButton(S.get("devRefreshUiBtn"));
    refreshUiBtn.addActionListener(
        e ->
            Main.applyFontToOpenWindows(
                AppPreferences.APP_FONT.get(), AppPreferences.getEffectiveUiFontSize()));

    final var flushPrefsBtn = new JButton(S.get("devFlushPrefsBtn"));
    flushPrefsBtn.addActionListener(
        e -> {
          try {
            AppPreferences.getPrefs().flush();
            JOptionPane.showMessageDialog(this, S.get("devPrefsFlushedMsg"));
          } catch (BackingStoreException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
          }
        });

    final var antiAliasCheck =
        new JCheckBox(S.get("layoutAntiAliasing"), AppPreferences.UI_ANTIALIASING.get());
    antiAliasCheck.addActionListener(
        e -> AppPreferences.UI_ANTIALIASING.set(antiAliasCheck.isSelected()));

    final var tickRateCheck =
        new JCheckBox(S.get("windowTickRate"), AppPreferences.SHOW_TICK_RATE.get());
    tickRateCheck.addActionListener(
        e -> AppPreferences.SHOW_TICK_RATE.set(tickRateCheck.isSelected()));

    tuningBox.add(gcBtn);
    tuningBox.add(refreshUiBtn);
    tuningBox.add(flushPrefsBtn);
    tuningBox.add(antiAliasCheck);
    tuningBox.add(tickRateCheck);

    panel.add(tuningBox, BorderLayout.CENTER);
    return panel;
  }

  private void refreshPerfStats() {
    final var rt = Runtime.getRuntime();
    final var usedMb = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    final var totalMb = rt.totalMemory() / (1024 * 1024);
    final var maxMb = rt.maxMemory() / (1024 * 1024);
    final var pct = maxMb > 0 ? (int) Math.min(100, (usedMb * 100) / maxMb) : 0;

    memoryBar.setValue(pct);
    memoryBar.setString(usedMb + " MB / " + maxMb + " MB (" + pct + "%)");
    memoryLabel.setText(
        String.format(
            "Heap Memory: %d MB used | %d MB allocated | %d MB max", usedMb, totalMb, maxMb));
    threadsLabel.setText("Active Threads: " + Thread.activeCount());

    var compCount = 0;
    final var openProjects = Projects.getOpenProjects();
    for (final var p : openProjects) {
      if (p.getCurrentCircuit() != null) {
        compCount += p.getCurrentCircuit().getNonWires().size();
      }
    }
    projectsLabel.setText(
        String.format(
            "Open Projects: %d | Active Circuit Components: %d", openProjects.size(), compCount));
    envLabel.setText(
        String.format(
            "Java %s | %s | LAF: %s | Locale: %s | Font: %s (%dpt)",
            System.getProperty("java.version"),
            System.getProperty("os.name"),
            UIManager.getLookAndFeel().getName(),
            LocaleManager.getLocale().toLanguageTag(),
            AppPreferences.APP_FONT.get().isBlank() ? "Default" : AppPreferences.APP_FONT.get(),
            AppPreferences.getEffectiveUiFontSize()));
  }

  private void updateLangLabel() {
    langCodeLabel.setText(S.get("devActiveLangLabel", targetLangCode));
  }

  private void loadModulesIntoData() {
    allRows.clear();
    final var seenModules = new LinkedHashMap<String, LocaleManager>();
    for (final var man : LocaleManager.getAllManagers()) {
      seenModules.putIfAbsent(man.getModuleName(), man);
    }
    for (final var entry : seenModules.entrySet()) {
      final var mod = entry.getKey();
      moduleFilter.addItem(mod);
      final var man = entry.getValue();
      final var keys = new ArrayList<>(man.getKeys());
      Collections.sort(keys);
      for (final var k : keys) {
        allRows.add(new EntryRow(mod, k, man.getEnglish(k), man.get(k)));
      }
    }
  }

  private void reloadAllStrings(boolean resetToEnglish) {
    final var seenModules = new LinkedHashMap<String, LocaleManager>();
    for (final var man : LocaleManager.getAllManagers()) {
      seenModules.putIfAbsent(man.getModuleName(), man);
    }
    allRows.clear();
    for (final var entry : seenModules.entrySet()) {
      final var mod = entry.getKey();
      final var man = entry.getValue();
      final var keys = new ArrayList<>(man.getKeys());
      Collections.sort(keys);
      for (final var k : keys) {
        final var en = man.getEnglish(k);
        final var val = resetToEnglish ? en : man.get(k);
        if (resetToEnglish) {
          LocaleManager.setRuntimeOverride(mod, k, en);
        }
        allRows.add(new EntryRow(mod, k, en, val));
      }
    }
    applyFilter();
  }

  private void applyFilter() {
    final var selMod = (String) moduleFilter.getSelectedItem();
    final var q = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
    filteredRows.clear();
    for (final var r : allRows) {
      if (selMod != null && !"ALL".equals(selMod) && !selMod.equals(r.module)) {
        continue;
      }
      if (!q.isEmpty()) {
        final var match =
            r.key.toLowerCase().contains(q)
                || r.english.toLowerCase().contains(q)
                || r.value.toLowerCase().contains(q);
        if (!match) continue;
      }
      filteredRows.add(r);
    }
    tableModel.fireTableDataChanged();
  }

  private void createNewLanguage() {
    final var code = JOptionPane.showInputDialog(this, S.get("devNewLanguagePrompt"), "th");
    if (code == null) return;
    final var trimmed = code.trim();
    if (!trimmed.matches("[a-z]{2,3}(_[A-Z]{2})?")) {
      JOptionPane.showMessageDialog(
          this, S.get("devInvalidLangCodeMsg"), S.get("devStudioTitle"), JOptionPane.WARNING_MESSAGE);
      return;
    }
    targetLangCode = trimmed;
    updateLangLabel();
    reloadAllStrings(true);
    LocaleManager.refreshLocale();
  }

  private void exportForGithub() {
    final var chooser = new JFileChooser();
    chooser.setDialogTitle(S.get("devExportChooserTitle"));
    chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
    if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
      return;
    }
    final var baseDir = chooser.getSelectedFile().toPath();
    final Map<String, Map<String, String>> byModule = new TreeMap<>();
    for (final var r : allRows) {
      byModule.computeIfAbsent(r.module, k -> new TreeMap<>()).put(r.key, r.value);
    }

    var filesWritten = 0;
    try {
      for (final var modEntry : byModule.entrySet()) {
        final var mod = modEntry.getKey();
        final Path modDir =
            baseDir.resolve("src/main/resources/resources/logisim/strings").resolve(mod);
        Files.createDirectories(modDir);
        final Path outFile = modDir.resolve(mod + "_" + targetLangCode + ".properties");
        final var sb = new StringBuilder();
        sb.append("# Logisim-evolution localization (").append(targetLangCode).append(")\n");
        for (final var kv : modEntry.getValue().entrySet()) {
          sb.append(kv.getKey())
              .append(" = ")
              .append(kv.getValue().replace("\n", "\\n"))
              .append("\n");
        }
        Files.writeString(outFile, sb.toString(), StandardCharsets.UTF_8);
        filesWritten++;
      }

      final var guide =
          """
          # How to Push This Translation to GitHub
          Language code: %s
          Exported modules: %d

          1. Copy the generated `src/` folder into your Logisim-evolution repository root.
          2. Add `%s` to `src/main/resources/resources/logisim/settings.properties` (`locales = ... %s`).
          3. Commit and push to GitHub:
             git add src/
             git commit -m "Add/update %s localization"
             git push
          """
              .formatted(targetLangCode, filesWritten, targetLangCode, targetLangCode, targetLangCode);
      Files.writeString(baseDir.resolve("GITHUB_UPLOAD_GUIDE.txt"), guide, StandardCharsets.UTF_8);

      JOptionPane.showMessageDialog(
          this,
          S.get("devExportSuccessMsg", filesWritten, targetLangCode, baseDir.toString()));
    } catch (IOException ex) {
      JOptionPane.showMessageDialog(this, ex.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  @Override
  public void dispose() {
    if (perfTimer != null) perfTimer.stop();
    super.dispose();
  }
}
