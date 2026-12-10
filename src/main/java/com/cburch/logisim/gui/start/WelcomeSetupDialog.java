/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim.gui.start;

import com.cburch.logisim.Main;
import com.cburch.logisim.prefs.AppPreferences;
import com.cburch.logisim.util.KhmerFontSupport;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.lang.reflect.InvocationTargetException;
import java.util.prefs.Preferences;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** First-run English welcome wizard allowing the user to pick Language, Font, and Theme Style. */
public final class WelcomeSetupDialog extends JDialog {
  private static final long serialVersionUID = 1L;

  private record LangItem(String code, String label) {
    @Override
    public String toString() {
      return label;
    }
  }

  private record ThemeItem(String id, String label, String lafClass, boolean followSystem) {
    @Override
    public String toString() {
      return label;
    }
  }

  private record AccentItem(String hex, String label) {
    @Override
    public String toString() {
      return label;
    }
  }

  private final JComboBox<LangItem> langBox;
  private final JComboBox<String> fontBox;
  private final JComboBox<String> fontSizeBox;
  private final JComboBox<ThemeItem> themeBox;
  private final JComboBox<AccentItem> accentBox;
  private final JLabel previewLabel;

  private WelcomeSetupDialog() {
    super((java.awt.Frame) null, "Welcome to Logisim-evolution", true);
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    setResizable(false);

    final var root = new JPanel(new BorderLayout(0, 16));
    root.setBorder(BorderFactory.createEmptyBorder(22, 26, 20, 26));

    // Header
    final var header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    final var title = new JLabel("Welcome to Logisim-evolution");
    title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
    title.setAlignmentX(Component.LEFT_ALIGNMENT);
    final var subtitle =
        new JLabel("Choose your language, font, and theme style before you begin.");
    subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
    subtitle.setForeground(UIManager.getColor("Label.disabledForeground"));
    subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
    header.add(title);
    header.add(Box.createVerticalStrut(4));
    header.add(subtitle);
    root.add(header, BorderLayout.NORTH);

    // Form card
    final var form = new JPanel(new GridBagLayout());
    form.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                UIManager.getColor("Component.borderColor") != null
                    ? UIManager.getColor("Component.borderColor")
                    : Color.LIGHT_GRAY,
                1,
                true),
            BorderFactory.createEmptyBorder(16, 18, 16, 18)));

    final var gbc = new GridBagConstraints();
    gbc.insets = new Insets(7, 6, 7, 10);
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // 1. Language
    langBox =
        new JComboBox<>(
            new LangItem[] {
              new LangItem("km", "Khmer (ភាសាខ្មែរ) — km"),
              new LangItem("en", "English — en"),
              new LangItem("fr", "French (Français) — fr"),
              new LangItem("de", "German (Deutsch) — de"),
              new LangItem("pt", "Portuguese (Português) — pt"),
              new LangItem("ru", "Russian (Русский) — ru"),
              new LangItem("zh", "Chinese (中文) — zh"),
            });

    // 2. Font & Size (directly under Language)
    fontBox = new JComboBox<>();
    fontBox.addItem("System Default");
    for (final var f : KhmerFontSupport.getOrderedFontFamilies()) {
      fontBox.addItem(f);
    }
    fontBox.setSelectedItem(KhmerFontSupport.DEFAULT_KHMER_FONT);

    fontSizeBox = new JComboBox<>(new String[] {"12", "13", "14", "15", "16", "18", "20"});
    fontSizeBox.setSelectedItem("15");

    // 3. Theme Style & Accent (after Font)
    themeBox =
        new JComboBox<>(
            new ThemeItem[] {
              new ThemeItem("system", "Follow System Theme (Auto)", "", true),
              new ThemeItem(
                  "maclight",
                  "Modern Light (macOS Style)",
                  "com.formdev.flatlaf.themes.FlatMacLightLaf",
                  false),
              new ThemeItem(
                  "macdark",
                  "Modern Dark (macOS Style)",
                  "com.formdev.flatlaf.themes.FlatMacDarkLaf",
                  false),
              new ThemeItem(
                  "intellij",
                  "IntelliJ Light",
                  "com.formdev.flatlaf.FlatIntelliJLaf",
                  false),
              new ThemeItem(
                  "darcula", "Darcula Dark", "com.formdev.flatlaf.FlatDarculaLaf", false),
            });

    accentBox =
        new JComboBox<>(
            new AccentItem[] {
              new AccentItem("", "Theme Default"),
              new AccentItem("#0066CC", "Ocean Blue"),
              new AccentItem("#0D9488", "Emerald Teal"),
              new AccentItem("#4F46E5", "Indigo"),
              new AccentItem("#D97706", "Warm Amber"),
              new AccentItem("#E11D48", "Crimson Rose"),
            });

    var row = 0;
    addRow(form, gbc, row++, "1. Language:", langBox);
    addRow(form, gbc, row++, "2. Application Font:", fontBox);
    addRow(form, gbc, row++, "    Font Size (pt):", fontSizeBox);
    addRow(form, gbc, row++, "3. Theme Style:", themeBox);
    addRow(form, gbc, row++, "    Accent Color:", accentBox);

    previewLabel = new JLabel("សួស្តី! Logisim-evolution Preview (15pt)");
    previewLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.gridwidth = 2;
    form.add(previewLabel, gbc);

    root.add(form, BorderLayout.CENTER);

    // Listeners for smart defaults + live preview
    langBox.addActionListener(
        e -> {
          final var sel = (LangItem) langBox.getSelectedItem();
          if (sel != null && "km".equals(sel.code())) {
            fontBox.setSelectedItem(KhmerFontSupport.DEFAULT_KHMER_FONT);
            fontSizeBox.setSelectedItem("15");
          } else {
            fontBox.setSelectedIndex(0);
            fontSizeBox.setSelectedItem("13");
          }
          updatePreview();
        });
    fontBox.addActionListener(e -> updatePreview());
    fontSizeBox.addActionListener(e -> updatePreview());
    updatePreview();

    // Footer button
    final var footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
    footer.setOpaque(false);
    final var startBtn = new JButton("Get Started");
    startBtn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
    startBtn.putClientProperty("JButton.buttonType", "roundRect");
    startBtn.setPreferredSize(new Dimension(140, 34));
    startBtn.addActionListener(e -> dispose());
    footer.add(startBtn);
    getRootPane().setDefaultButton(startBtn);
    root.add(footer, BorderLayout.SOUTH);

    setContentPane(root);
    pack();
    setLocationRelativeTo(null);
  }

  private static void addRow(
      JPanel panel, GridBagConstraints gbc, int row, String labelText, Component field) {
    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.gridwidth = 1;
    gbc.weightx = 0.0;
    final var lbl = new JLabel(labelText);
    lbl.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
    panel.add(lbl, gbc);

    gbc.gridx = 1;
    gbc.weightx = 1.0;
    field.setPreferredSize(new Dimension(260, 30));
    panel.add(field, gbc);
  }

  private void updatePreview() {
    final var lang = (LangItem) langBox.getSelectedItem();
    final var fontSel = (String) fontBox.getSelectedItem();
    final var sizeSel = (String) fontSizeBox.getSelectedItem();
    var size = 14;
    try {
      if (sizeSel != null) size = Integer.parseInt(sizeSel);
    } catch (NumberFormatException ignored) {
    }
    final var family =
        (fontSel == null || "System Default".equals(fontSel)) ? Font.SANS_SERIF : fontSel;
    previewLabel.setFont(new Font(family, Font.PLAIN, size));
    if (lang != null && "km".equals(lang.code())) {
      previewLabel.setText("មើលជាមុន៖ សៀគ្វីតក្កវិទ្យា Logisim-evolution (" + size + "pt)");
    } else {
      previewLabel.setText("Preview: Digital Logic Simulator (" + size + "pt)");
    }
    pack();
  }

  public static void showWelcome(Preferences node) {
    final Runnable runner =
        () -> {
          final var dlg = new WelcomeSetupDialog();
          dlg.setVisible(true);

          final var lang = (LangItem) dlg.langBox.getSelectedItem();
          final var font = (String) dlg.fontBox.getSelectedItem();
          final var sizeStr = (String) dlg.fontSizeBox.getSelectedItem();
          final var theme = (ThemeItem) dlg.themeBox.getSelectedItem();
          final var accent = (AccentItem) dlg.accentBox.getSelectedItem();

          node.put("locale", lang != null ? lang.code() : "en");
          node.put(
              "AppFont",
              (font == null || "System Default".equals(font)) ? "" : font);
          var size = 14;
          try {
            if (sizeStr != null) size = Integer.parseInt(sizeStr);
          } catch (NumberFormatException ignored) {
          }
          node.putInt(AppPreferences.APP_FONT_SIZE_KEY, size);

          if (theme != null) {
            node.putBoolean(AppPreferences.FOLLOW_SYSTEM_THEME_KEY, theme.followSystem());
            if (!theme.followSystem() && !theme.lafClass().isEmpty()) {
              node.put(AppPreferences.LookAndFeel.getIdentifier(), theme.lafClass());
            }
          }
          if (accent != null && !accent.hex().isEmpty()) {
            node.put(AppPreferences.UI_ACCENT_COLOR.getIdentifier(), accent.hex());
          }
          Main.applyAccentColor(accent != null ? accent.hex() : "");
        };

    if (SwingUtilities.isEventDispatchThread()) {
      runner.run();
    } else {
      try {
        SwingUtilities.invokeAndWait(runner);
      } catch (InterruptedException | InvocationTargetException e) {
        node.put("locale", "km");
        node.put("AppFont", KhmerFontSupport.DEFAULT_KHMER_FONT);
        node.putInt(AppPreferences.APP_FONT_SIZE_KEY, AppPreferences.DEFAULT_KHMER_UI_FONT_SIZE);
      }
    }
  }
}
