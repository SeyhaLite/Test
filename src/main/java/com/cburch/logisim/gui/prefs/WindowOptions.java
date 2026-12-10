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
import com.cburch.logisim.data.Direction;
import com.cburch.logisim.fpga.gui.ZoomSlider;
import com.cburch.logisim.prefs.AppPreferences;
import com.cburch.logisim.util.KhmerFontSupport;
import com.cburch.logisim.proj.Projects;
import com.cburch.logisim.util.TableLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import java.util.Objects;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class WindowOptions extends OptionsPanel {
  private static final long serialVersionUID = 1L;
  private final PrefBoolean[] checks;
  private final PrefOptionList canvasPlacement;
  private final PrefOptionList toolbarPlacement;
  private final PrefOptionList circuitOpenZoom;

  private final JButton resetWindowLayoutButton;
  private final ColorChooserButton canvasBgColor;
  private final JLabel canvasBgColorTitle;
  private final ColorChooserButton gridBgColor;
  private final JLabel gridBgColorTitle;
  private final ColorChooserButton gridDotColor;
  private final JLabel gridDotColorTitle;
  private final ColorChooserButton gridZoomedDotColor;
  private final JLabel gridZoomedDotColorTitle;
  private final ColorChooserButton componentColor;
  private final JLabel componentColorTitle;
  private final ColorChooserButton componentIconColor;
  private final JLabel componentIconColorTitle;
  private final ColorChooserButton textToolColor;
  private final JLabel textToolColorTitle;
  private final JButton gridColorsResetButton;

  private final ZoomSlider zoomValue;
  private final JButton zoomAutoButton;
  private final JLabel lookfeelLabel;
  private final JLabel localeLabel;
  private final JComponent localeSelector;
  private final JLabel appFontLabel;
  private final JLabel appFontSizeLabel;
  private final JLabel accentColorLabel;
  private final JComboBox<String> accentColor;
  private final PrefBoolean allowInternetCheck;
  private final PrefBoolean devModeCheck;
  private final JButton openDevStudioButton;
  private final JLabel restartWarning;
  private final JLabel restartWarningSpacer;
  private final JLabel zoomLabel;
  private final JTextArea zoomFactorImportant;
  private final JComboBox<String> lookAndFeel;
  private final PrefBoolean followSystemTheme;
  private final JLabel editorThemeLabel;
  private final JComboBox<String> editorTheme;
  private final JComboBox<String> appFont;
  private final JComboBox<String> appFontSize;
  private final LookAndFeelInfo[] lookAndFeelInfos;
  private int index = 0;
  // Kept in a field because preference listeners are held weakly.
  private final PropertyChangeListener lookAndFeelListener = event -> syncLookAndFeel();

  private String initialAppFont;
  private int initialAppFontSize;
  private String initialLookAndFeel;
  private boolean updatingFontControls = false;

  protected final String cmdResetWindowLayout = "reset-window-layout";
  protected final String cmdResetGridColors = "reset-grid-colors";
  protected final String cmdSetAutoScaleFactor = "set-auto-scale-factor";

  public WindowOptions(PreferencesFrame window) {
    super(window);

    final var listener = new SettingsChangeListener();
    final var panel = new JPanel(new TableLayout(2));

    checks =
        new PrefBoolean[] {
          new PrefBoolean(AppPreferences.UI_ANTIALIASING, S.getter("layoutAntiAliasing")),
          new PrefBoolean(AppPreferences.USE_HEADER_BAR, S.getter("windowUseHeaderBar")),
          new PrefBoolean(AppPreferences.SHOW_TICK_RATE, S.getter("windowTickRate")),
          new PrefBoolean(
              AppPreferences.SEARCH_DOUBLE_SHIFT, S.getter("windowSearchDoubleShift")),
          new PrefBoolean(
              AppPreferences.RECENTER_ON_DOUBLE_MIDDLE_MOUSE,
              S.getter("windowRecenterOnDoubleMiddleMouse")),
        };

    canvasPlacement =
        new PrefOptionList(
            AppPreferences.CANVAS_PLACEMENT,
            S.getter("windowCanvasLocation"),
            new PrefOption[] {
              new PrefOption(Direction.EAST.toString(), Direction.EAST.getDisplayGetter()),
              new PrefOption(Direction.WEST.toString(), Direction.WEST.getDisplayGetter())
            });

    toolbarPlacement =
        new PrefOptionList(
            AppPreferences.TOOLBAR_PLACEMENT,
            S.getter("windowToolbarLocation"),
            new PrefOption[] {
              new PrefOption(Direction.NORTH.toString(), Direction.NORTH.getDisplayGetter()),
              new PrefOption(Direction.SOUTH.toString(), Direction.SOUTH.getDisplayGetter()),
              new PrefOption(Direction.EAST.toString(), Direction.EAST.getDisplayGetter()),
              new PrefOption(Direction.WEST.toString(), Direction.WEST.getDisplayGetter()),
              new PrefOption(AppPreferences.TOOLBAR_HIDDEN, S.getter("windowToolbarHidden"))
            });

    circuitOpenZoom =
        new PrefOptionList(
            AppPreferences.OPEN_CIRCUIT_ZOOM,
            S.getter("windowCircuitOpenZoom"),
            new PrefOption[] {
              new PrefOption(AppPreferences.ZOOM_OPEN_FIT, S.getter("windowCircuitOpenZoomFit")),
              new PrefOption(
                  AppPreferences.ZOOM_OPEN_LAST_USED, S.getter("windowCircuitOpenZoomLastUsed"))
            });

    panel.add(canvasPlacement.getJLabel());
    panel.add(canvasPlacement.getJComboBox());

    panel.add(toolbarPlacement.getJLabel());
    panel.add(toolbarPlacement.getJComboBox());

    panel.add(circuitOpenZoom.getJLabel());
    panel.add(circuitOpenZoom.getJComboBox());

    canvasBgColorTitle = new JLabel(S.get("windowCanvasBgColor"));
    canvasBgColor = new ColorChooserButton(window, AppPreferences.CANVAS_BG_COLOR);
    panel.add(canvasBgColorTitle);
    panel.add(canvasBgColor);
    gridBgColorTitle = new JLabel(S.get("windowGridBgColor"));
    gridBgColor = new ColorChooserButton(window, AppPreferences.GRID_BG_COLOR);
    panel.add(gridBgColorTitle);
    panel.add(gridBgColor);
    gridDotColorTitle = new JLabel(S.get("windowGridDotColor"));
    gridDotColor = new ColorChooserButton(window, AppPreferences.GRID_DOT_COLOR);
    panel.add(gridDotColorTitle);
    panel.add(gridDotColor);
    gridZoomedDotColorTitle = new JLabel(S.get("windowGridZoomedDotColor"));
    gridZoomedDotColor = new ColorChooserButton(window, AppPreferences.GRID_ZOOMED_DOT_COLOR);
    panel.add(gridZoomedDotColorTitle);
    panel.add(gridZoomedDotColor);
    componentColorTitle = new JLabel(S.get("windowComponentColor"));
    componentColor = new ColorChooserButton(window, AppPreferences.COMPONENT_COLOR);
    panel.add(componentColorTitle);
    panel.add(componentColor);
    componentIconColorTitle = new JLabel(S.get("windowComponentIconColor"));
    componentIconColor = new ColorChooserButton(window, AppPreferences.COMPONENT_ICON_COLOR);
    panel.add(componentIconColorTitle);
    panel.add(componentIconColor);
    textToolColorTitle = new JLabel(S.get("windowTextToolColor"));
    textToolColor = new ColorChooserButton(window, AppPreferences.TEXT_TOOL_COLOR);
    panel.add(textToolColorTitle);
    panel.add(textToolColor);

    gridColorsResetButton = new JButton();
    gridColorsResetButton.addActionListener(listener);
    gridColorsResetButton.setActionCommand(cmdResetGridColors);
    gridColorsResetButton.setText(S.get("windowGridColorsReset"));
    panel.add(new JLabel());
    panel.add(gridColorsResetButton);

    panel.add(new JLabel(" "));
    panel.add(new JLabel(" "));
    panel.add(new JLabel(" "));

    zoomFactorImportant = new JTextArea(S.get("windowToolbarImportant"));
    zoomFactorImportant.setFont(zoomFactorImportant.getFont().deriveFont(Font.ITALIC));
    zoomFactorImportant.setEditable(false);
    panel.add(zoomFactorImportant);

    zoomLabel = new JLabel(S.get("windowToolbarZoomfactor"));
    zoomValue =
        new ZoomSlider(
            JSlider.HORIZONTAL, 100, 300, (int) (AppPreferences.SCALE_FACTOR.get() * 100));
    zoomAutoButton = new JButton();
    zoomAutoButton.addActionListener(listener);
    zoomAutoButton.setActionCommand(cmdSetAutoScaleFactor);
    zoomAutoButton.setText(S.get("windowSetAutoScaleFactor"));
    panel.add(zoomLabel);
    panel.add(zoomValue);
    panel.add(new JLabel(" "));
    panel.add(zoomAutoButton);
    zoomValue.addChangeListener(listener);

    panel.add(new JLabel(" "));
    panel.add(new JLabel(" "));

    // Initialize components before adding
    lookAndFeel = new JComboBox<>();
    lookAndFeelInfos = UIManager.getInstalledLookAndFeels();
    initialLookAndFeel = AppPreferences.LookAndFeel.get();
    for (var i = 0; i < lookAndFeelInfos.length; i++) {
      lookAndFeel.addItem(lookAndFeelInfos[i].getName());
      if (lookAndFeelInfos[i].getClassName().equals(initialLookAndFeel)) {
        lookAndFeel.setSelectedIndex(index = i);
      }
    }

    followSystemTheme =
        new PrefBoolean(AppPreferences.FollowSystemTheme, S.getter("windowFollowSystemTheme"));
    lookAndFeel.setEnabled(!followSystemTheme.isSelected());

    editorTheme = new JComboBox<>();
    editorTheme.addItem("Default");
    editorTheme.addItem("Dark");
    editorTheme.addItem("Monokai");
    editorTheme.addItem("Eclipse");
    editorTheme.addItem("IDEA");
    editorTheme.addItem("Visual Studio");
    editorTheme.addItem("Druid");
    updateEditorThemeSelection();
    editorThemeLabel = new JLabel(S.get("windowEditorTheme"));

    localeLabel = new JLabel(S.get("intlLocale") + " ");
    localeSelector = S.createLocaleSelector();

    appFont = new JComboBox<>();
    appFont.addItem(S.get("windowAppFontDefault"));
    for (String f : KhmerFontSupport.getOrderedFontFamilies()) {
      appFont.addItem(f);
    }
    initialAppFont = AppPreferences.APP_FONT.get();
    appFont.setSelectedItem((initialAppFont == null || initialAppFont.isEmpty())
        ? S.get("windowAppFontDefault") : initialAppFont);

    appFontLabel = new JLabel(S.get("windowAppFont"));

    appFontSize = new JComboBox<>();
    appFontSize.addItem(S.get("windowAppFontSizeDefault"));
    for (final var sz : new int[] {12, 13, 14, 15, 16, 18, 20, 22, 24}) {
      appFontSize.addItem(Integer.toString(sz));
    }
    initialAppFontSize = AppPreferences.APP_FONT_SIZE.get();
    if (initialAppFontSize > 0) {
      final var sizeStr = Integer.toString(initialAppFontSize);
      var found = false;
      for (var i = 0; i < appFontSize.getItemCount(); i++) {
        if (sizeStr.equals(appFontSize.getItemAt(i))) {
          found = true;
          break;
        }
      }
      if (!found) {
        appFontSize.addItem(sizeStr);
      }
      appFontSize.setSelectedItem(sizeStr);
    } else {
      appFontSize.setSelectedIndex(0);
    }
    appFontSizeLabel = new JLabel(S.get("windowAppFontSize"));

    accentColorLabel = new JLabel(S.get("windowAccentColor"));
    accentColor = new JComboBox<>(new String[] {
      S.get("windowAccentDefault"),
      S.get("windowAccentBlue"),
      S.get("windowAccentTeal"),
      S.get("windowAccentIndigo"),
      S.get("windowAccentAmber"),
      S.get("windowAccentRose"),
      S.get("windowAccentCustom")
    });
    final var curAccent = AppPreferences.UI_ACCENT_COLOR.get();
    if ("#0066CC".equalsIgnoreCase(curAccent)) accentColor.setSelectedIndex(1);
    else if ("#0D9488".equalsIgnoreCase(curAccent)) accentColor.setSelectedIndex(2);
    else if ("#4F46E5".equalsIgnoreCase(curAccent)) accentColor.setSelectedIndex(3);
    else if ("#D97706".equalsIgnoreCase(curAccent)) accentColor.setSelectedIndex(4);
    else if ("#E11D48".equalsIgnoreCase(curAccent)) accentColor.setSelectedIndex(5);
    else if (curAccent != null && !curAccent.isBlank()) accentColor.setSelectedIndex(6);
    else accentColor.setSelectedIndex(0);

    allowInternetCheck = new PrefBoolean(AppPreferences.ALLOW_INTERNET_ACCESS, S.getter("windowAllowInternet"));
    devModeCheck = new PrefBoolean(AppPreferences.DEV_MODE, S.getter("windowDevMode"));
    openDevStudioButton = new JButton(S.get("windowOpenDevStudio"));
    openDevStudioButton.setEnabled(Boolean.TRUE.equals(AppPreferences.DEV_MODE.get()));

    // Add components
    lookfeelLabel = new JLabel(S.get("windowToolbarLookandfeel"));
    panel.add(lookfeelLabel);
    panel.add(lookAndFeel);
    lookAndFeel.addActionListener(listener);
    AppPreferences.LookAndFeel.addPropertyChangeListener(lookAndFeelListener);

    panel.add(new JLabel());
    panel.add(followSystemTheme);
    followSystemTheme.addActionListener(listener);

    panel.add(editorThemeLabel);
    panel.add(editorTheme);
    editorTheme.addActionListener(listener);

    panel.add(localeLabel);
    panel.add(localeSelector);

    panel.add(appFontLabel);
    panel.add(appFont);
    appFont.addActionListener(listener);

    panel.add(appFontSizeLabel);
    panel.add(appFontSize);
    appFontSize.addActionListener(listener);

    panel.add(accentColorLabel);
    panel.add(accentColor);
    accentColor.addActionListener(listener);

    panel.add(new JLabel());
    panel.add(allowInternetCheck);

    panel.add(new JLabel());
    panel.add(devModeCheck);
    devModeCheck.addActionListener(listener);

    panel.add(new JLabel());
    panel.add(openDevStudioButton);
    openDevStudioButton.addActionListener(listener);

    restartWarning = new CollapsibleLabel(S.get("windowRestartWarning"));
    restartWarning.setFont(restartWarning.getFont().deriveFont(Font.ITALIC));
    restartWarning.setIcon(UIManager.getIcon("OptionPane.warningIcon"));
    restartWarning.setVisible(false);

    restartWarningSpacer = new CollapsibleLabel(" ");
    restartWarningSpacer.setVisible(false);

    panel.add(restartWarningSpacer);
    panel.add(restartWarning);

    setLayout(new TableLayout(1));
    resetWindowLayoutButton = new JButton();
    resetWindowLayoutButton.addActionListener(listener);
    resetWindowLayoutButton.setActionCommand(cmdResetWindowLayout);
    resetWindowLayoutButton.setText(S.get("windowToolbarReset"));
    add(resetWindowLayoutButton);
    for (final var check : checks) {
      add(check);
    }
    add(panel);
  }

  static void applyLookAndFeelGlobally(String lafClassName) {
    try {
      UIManager.setLookAndFeel(lafClassName);
      for (final var win : Window.getWindows()) {
        SwingUtilities.updateComponentTreeUI(win);
      }
      // Rebuild default circuit appearances to pick up new component colors
      for (final var proj : Projects.getOpenProjects()) {
        for (final var circuit : proj.getLogisimFile().getCircuits()) {
          if (circuit.getAppearance().isDefaultAppearance()) {
            circuit.getAppearance().recomputeDefaultAppearance();
          }
        }
        proj.getFrame().repaint();
      }
    } catch (IllegalAccessException
        | UnsupportedLookAndFeelException
        | InstantiationException
        | ClassNotFoundException ignored) {
    }
  }

  // The look and feel can change without the combo boxes, when following the system theme.
  private void syncLookAndFeel() {
    SwingUtilities.invokeLater(() -> {
      final var current = AppPreferences.LookAndFeel.get();
      for (var i = 0; i < lookAndFeelInfos.length; i++) {
        if (lookAndFeelInfos[i].getClassName().equals(current) && i != index) {
          index = i;
          lookAndFeel.setSelectedIndex(i);
        }
      }
      updateEditorThemeSelection();
    });
  }

  private void updateEditorThemeSelection() {
    final var preference =
        AppPreferences.isDarkTheme(AppPreferences.LookAndFeel.get())
            ? AppPreferences.DARK_EDITOR_THEME
            : AppPreferences.LIGHT_EDITOR_THEME;
    final var selectedTheme = preference.get();
    for (var i = 0; i < AppPreferences.EDITOR_THEMES.length; i++) {
      if (AppPreferences.EDITOR_THEMES[i].equals(selectedTheme)) {
        editorTheme.setSelectedIndex(i);
        return;
      }
    }
  }

  @Override
  public String getHelpText() {
    return S.get("windowHelp");
  }

  @Override
  public String getTitle() {
    return S.get("windowTitle");
  }

  @Override
  public void localeChanged() {
    for (final var check : checks) {
      check.localeChanged();
    }
    toolbarPlacement.localeChanged();
    circuitOpenZoom.localeChanged();
    zoomLabel.setText(S.get("windowToolbarZoomfactor"));
    lookfeelLabel.setText(S.get("windowToolbarLookandfeel"));
    followSystemTheme.localeChanged();
    editorThemeLabel.setText(S.get("windowEditorTheme"));
    localeLabel.setText(S.get("intlLocale") + " ");
    appFontLabel.setText(S.get("windowAppFont"));
    appFontSizeLabel.setText(S.get("windowAppFontSize"));
    accentColorLabel.setText(S.get("windowAccentColor"));
    allowInternetCheck.localeChanged();
    devModeCheck.localeChanged();
    openDevStudioButton.setText(S.get("windowOpenDevStudio"));
    updatingFontControls = true;
    try {
      final var curFont = AppPreferences.APP_FONT.get();
      appFont.removeItemAt(0);
      appFont.insertItemAt(S.get("windowAppFontDefault"), 0);
      if (curFont == null || curFont.isEmpty()) {
        appFont.setSelectedIndex(0);
      }
      final var curSize = AppPreferences.APP_FONT_SIZE.get();
      appFontSize.removeItemAt(0);
      appFontSize.insertItemAt(S.get("windowAppFontSizeDefault"), 0);
      if (curSize <= 0) {
        appFontSize.setSelectedIndex(0);
      }
    } finally {
      updatingFontControls = false;
    }
    restartWarning.setText(S.get("windowRestartWarning"));
    zoomFactorImportant.setText(S.get("windowToolbarImportant"));
    resetWindowLayoutButton.setText(S.get("windowToolbarReset"));
    canvasBgColorTitle.setText(S.get("windowCanvasBgColor"));
    gridBgColorTitle.setText(S.get("windowGridBgColor"));
    gridDotColorTitle.setText(S.get("windowGridDotColor"));
    gridZoomedDotColorTitle.setText(S.get("windowGridZoomedDotColor"));
    componentColorTitle.setText(S.get("windowComponentColor"));
    componentIconColorTitle.setText(S.get("windowComponentIconColor"));
    textToolColorTitle.setText(S.get("windowTextToolColor"));
    gridColorsResetButton.setText(S.get("windowGridColorsReset"));
    zoomAutoButton.setText(S.get("windowSetAutoScaleFactor"));
  }

  private class SettingsChangeListener implements ChangeListener, ActionListener {

    @Override
    public void stateChanged(ChangeEvent e) {
      final var source = (JSlider) e.getSource();
      if (!source.getValueIsAdjusting()) {
        int value = source.getValue();
        AppPreferences.SCALE_FACTOR.set((double) value / 100.0);
        final var nowOpen = Projects.getOpenProjects();
        for (final var proj : nowOpen) {
          proj.getFrame().revalidate();
          proj.getFrame().repaint();
        }
      }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource().equals(lookAndFeel)) {
        int newIndex = lookAndFeel.getSelectedIndex();
        if (newIndex != index && newIndex >= 0 && newIndex < lookAndFeelInfos.length) {
          index = newIndex;
          SystemThemeWatcher.remember(lookAndFeelInfos[index].getClassName());
          AppPreferences.LookAndFeel.set(lookAndFeelInfos[index].getClassName());
          // The theme preference listeners have loaded this theme's colors before this refresh.
          AppPreferences.applyThemeColors();
          applyLookAndFeelGlobally(lookAndFeelInfos[index].getClassName());
          updateEditorThemeSelection();
        }
        checkRestartWarning();
      } else if (e.getSource().equals(followSystemTheme)) {
        lookAndFeel.setEnabled(!followSystemTheme.isSelected());
      } else if (e.getSource().equals(editorTheme)) {
        final var selectedIndex = editorTheme.getSelectedIndex();
        if (selectedIndex >= 0 && selectedIndex < AppPreferences.EDITOR_THEMES.length) {
          final var preference =
              AppPreferences.isDarkTheme(AppPreferences.LookAndFeel.get())
                  ? AppPreferences.DARK_EDITOR_THEME
                  : AppPreferences.LIGHT_EDITOR_THEME;
          preference.set(AppPreferences.EDITOR_THEMES[selectedIndex]);
        }
      } else if (e.getSource().equals(appFont) && !updatingFontControls) {
        String val = (String) appFont.getSelectedItem();
        AppPreferences.APP_FONT.set(S.get("windowAppFontDefault").equals(val) ? "" : val);
        applyFontSettingsLive();
        checkRestartWarning();
      } else if (e.getSource().equals(accentColor) && !updatingFontControls) {
        final var idx = accentColor.getSelectedIndex();
        String hex = switch (idx) {
          case 1 -> "#0066CC";
          case 2 -> "#0D9488";
          case 3 -> "#4F46E5";
          case 4 -> "#D97706";
          case 5 -> "#E11D48";
          case 6 -> {
            final var chosen = JColorChooser.showDialog(WindowOptions.this, S.get("windowAccentColor"), Color.decode("#0066CC"));
            yield chosen == null ? AppPreferences.UI_ACCENT_COLOR.get() : String.format("#%02X%02X%02X", chosen.getRed(), chosen.getGreen(), chosen.getBlue());
          }
          default -> "";
        };
        AppPreferences.UI_ACCENT_COLOR.set(hex == null ? "" : hex);
        Main.applyAccentColor(hex);
        applyLookAndFeelGlobally(AppPreferences.LookAndFeel.get());
        applyFontSettingsLive();
      } else if (e.getSource().equals(devModeCheck)) {
        openDevStudioButton.setEnabled(devModeCheck.isSelected());
      } else if (e.getSource().equals(openDevStudioButton)) {
        DevStudioDialog.showStudio(WindowOptions.this);
      } else if (e.getSource().equals(appFontSize) && !updatingFontControls) {
        String val = (String) appFontSize.getSelectedItem();
        if (val == null || S.get("windowAppFontSizeDefault").equals(val)) {
          AppPreferences.APP_FONT_SIZE.set(0);
        } else {
          try {
            AppPreferences.APP_FONT_SIZE.set(Integer.parseInt(val.trim()));
          } catch (NumberFormatException ignored) {
            AppPreferences.APP_FONT_SIZE.set(0);
          }
        }
        applyFontSettingsLive();
        checkRestartWarning();
      } else if (e.getActionCommand().equals(cmdResetWindowLayout)) {
        AppPreferences.resetWindow();
        final var nowOpen = Projects.getOpenProjects();
        for (final var proj : nowOpen) {
          proj.getFrame().resetLayout();
          proj.getFrame().revalidate();
          proj.getFrame().repaint();
        }
      } else if (e.getActionCommand().equals(cmdResetGridColors)) {
        //        AppPreferences.resetWindow();
        final var nowOpen = Projects.getOpenProjects();
        // Reset only the colors stored for the currently selected theme.
        AppPreferences.setDefaultGridColors();
        for (final var proj : nowOpen) {
          proj.getFrame().repaint();
        }
      } else if (e.getActionCommand().equals(cmdSetAutoScaleFactor)) {
        final var tmp = AppPreferences.getAutoScaleFactor();
        AppPreferences.SCALE_FACTOR.set(tmp);
        AppPreferences.getPrefs().remove(AppPreferences.SCALE_FACTOR.getIdentifier());
        zoomValue.setValue((int) (tmp * 100));
      }
    }

    private void applyFontSettingsLive() {
      Main.applyFontToOpenWindows(AppPreferences.APP_FONT.get(), AppPreferences.getEffectiveUiFontSize());
    }

    private void checkRestartWarning() {
      boolean show = !Objects.equals(AppPreferences.APP_FONT.get(), initialAppFont)
          || !Objects.equals(AppPreferences.APP_FONT_SIZE.get(), initialAppFontSize);
      restartWarning.setVisible(show);
      restartWarningSpacer.setVisible(show);
    }
  }

  private static class CollapsibleLabel extends JLabel {
    public CollapsibleLabel(String text) {
      super(text);
    }

    @Override
    public Dimension getPreferredSize() {
      if (!isVisible()) {
        return new Dimension(0, 0);
      }
      return super.getPreferredSize();
    }
  }
}
