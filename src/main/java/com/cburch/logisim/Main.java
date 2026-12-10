/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim;

import com.cburch.logisim.generated.BuildInfo;
import com.cburch.logisim.gui.generic.OptionPane;
import com.cburch.logisim.gui.prefs.SystemThemeWatcher;
import com.cburch.logisim.gui.start.Startup;
import com.cburch.logisim.gui.start.WelcomeSetupDialog;
import com.cburch.logisim.prefs.AppPreferences;
import com.cburch.logisim.util.KhmerFontSupport;
import com.cburch.logisim.util.LocaleManager;
import com.cburch.logisim.util.NetworkGuard;
import com.cburch.logisim.util.SystemTheme;
import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.Window;
import java.util.Collections;
import java.awt.GraphicsEnvironment;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;
import javax.swing.JMenu;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.FontUIResource;

public class Main {
  /**
   * Application entry point.
   *
   * @param args Optional arguments.
   */
  public static void main(String[] args) {
    // This must stay the first statement: AppPreferences writes themeColors keys when it first
    // loads, and after that the node is never empty.
    NetworkGuard.install();
    final var node = Preferences.userNodeForPackage(Main.class);
    final var newInstall = isNewInstall(node);
    if (newInstall) {
      node.putBoolean(AppPreferences.FOLLOW_SYSTEM_THEME_KEY, true);
      node.put("locale", "km");
      node.put("AppFont", KhmerFontSupport.DEFAULT_KHMER_FONT);
      node.putInt(AppPreferences.APP_FONT_SIZE_KEY, AppPreferences.DEFAULT_KHMER_UI_FONT_SIZE);
    }

    // To print debug log level information, run with:
    //    java -Dorg.slf4j.simpleLogger.defaultLogLevel=debug
    // or uncomment next line
    // System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "debug");

    System.setProperty("apple.awt.application.name", BuildInfo.name);
    try {
      if (!GraphicsEnvironment.isHeadless()) {
        FlatLightLaf.installLafInfo();
        FlatDarkLaf.installLafInfo();
        FlatIntelliJLaf.installLafInfo();
        FlatDarculaLaf.installLafInfo();
        FlatMacLightLaf.installLafInfo();
        FlatMacDarkLaf.installLafInfo();

        KhmerFontSupport.registerBundledFonts();
        applyModernUiStyling();

        if (newInstall) {
          UIManager.setLookAndFeel(FlatMacLightLaf.class.getName());
          WelcomeSetupDialog.showWelcome(node);
        }

        applyAccentColor(AppPreferences.UI_ACCENT_COLOR.get());
        if (AppPreferences.FollowSystemTheme.get()) {
          SystemThemeWatcher.useSystemTheme(SystemTheme.detect());
        }
        UIManager.setLookAndFeel(AppPreferences.LookAndFeel.get());
        AppPreferences.applyThemeColors();
        SystemThemeWatcher.init();
        var appFont = AppPreferences.APP_FONT.get();
        if ((appFont == null || appFont.isBlank())
            && "km".equals(LocaleManager.getLocale().getLanguage())) {
          appFont = KhmerFontSupport.DEFAULT_KHMER_FONT;
        }
        final var uiFontSize = AppPreferences.getEffectiveUiFontSize();
        if ((appFont != null && !appFont.isBlank()) || uiFontSize > 0) {
          updateGlobalFont(appFont, uiFontSize);
        } else {
          final var tooltipFont = UIManager.get("ToolTip.font");
          if (tooltipFont != null) {
            UIManager.put("ToolTip.font",
                ((Font) tooltipFont).deriveFont(Font.BOLD, AppPreferences.getScaled(12))
            );
          }
          final var treeFont = UIManager.get("Tree.font");
          if (treeFont != null) {
            UIManager.put("Tree.font",
                ((Font) treeFont).deriveFont(Font.BOLD, AppPreferences.getScaled(12))
            );
          }
          final var menuItemFont = UIManager.get("MenuItem.acceleratorFont");
          if (menuItemFont != null) {
            UIManager.put("MenuItem.acceleratorFont",
                ((Font) menuItemFont).deriveFont(Font.PLAIN, AppPreferences.getScaled(12))
            );
          }
        }
      }
    } catch (ClassNotFoundException
        | UnsupportedLookAndFeelException
        | IllegalAccessException
        | InstantiationException e) {
      e.printStackTrace();
    }

    final var startup = Startup.parseArgs(args);
    if (startup == null) System.exit(10);
    if (startup.shallQuit()) System.exit(0);

    try {
      startup.run();
    } catch (Throwable e) {
      final var strWriter = new StringWriter();
      final var printWriter = new PrintWriter(strWriter);
      e.printStackTrace(printWriter);
      OptionPane.showMessageDialog(null, strWriter.toString());
      System.exit(100);
    }
  }

  // Treat a failure to read the node as an existing install, so the theme is left alone.
  static boolean isNewInstall(Preferences node) {
    try {
      return node.keys().length == 0;
    } catch (BackingStoreException e) {
      return false;
    }
  }

  public static boolean headless = false;

  // FloppyDisk unicode character: https://charbase.com/1f4be-unicode-floppy-disk
  public static final String DIRTY_MARKER_UNICODE = "💾";
  public static final String DIRTY_MARKER = "*";

  public static boolean hasGui() {
    return !headless;
  }

  /**
   * Updates all UI defaults to use the specified font family.
   * It ensures that the preferred font is applied across
   * all Look and Feels (FlatLaf, Metal, Nimbus, etc.).
   * A blank preference leaves the look-and-feel fonts unchanged.
   */
  public static void updateGlobalFont(String appFont) {
    updateGlobalFont(appFont, 0);
  }

  public static void updateGlobalFont(String appFont, int uiFontSize) {
    final var hasFont = appFont != null && !appFont.isBlank();
    if (!hasFont && uiFontSize <= 0) {
      return;
    }

    if (hasFont) {
      try {
        com.formdev.flatlaf.FlatLaf.setPreferredFontFamily(appFont);
      } catch (Throwable ignored) {
        // Ignore if FlatLaf is not available or fails
      }
    }

    // This catches standard Swing themes (e.g., Metal, System) and FlatLaf UI defaults
    final var defaults = UIManager.getDefaults();
    final var keysEnumeration = defaults.keys();
    final var keysList = new java.util.ArrayList<Object>();
    while (keysEnumeration.hasMoreElements()) {
      keysList.add(keysEnumeration.nextElement());
    }

    for (final var key : keysList) {
      final var value = defaults.get(key);
      if (value instanceof FontUIResource originalFont) {
        final var family = hasFont ? appFont : originalFont.getFamily();
        final var preferredStyle = hasFont
            ? AppPreferences.getPreferredFontStyle(family)
            : originalFont.getStyle();
        final var newStyle = (hasFont && preferredStyle == Font.PLAIN)
            ? Font.PLAIN
            : originalFont.getStyle();
        final var newSize = (uiFontSize > 0)
            ? Math.max(10, uiFontSize + (originalFont.getSize() - 12))
            : originalFont.getSize();

        defaults.put(key, new FontUIResource(family, newStyle, newSize));
      }
    }

    final var fallbackFont = UIManager.getFont("Label.font");
    final var baseFamily = hasFont
        ? appFont
        : (fallbackFont != null ? fallbackFont.getFamily() : Font.SANS_SERIF);
    final var baseStyle = hasFont ? AppPreferences.getPreferredFontStyle(baseFamily) : Font.PLAIN;
    final var baseSize = uiFontSize > 0 ? uiFontSize : AppPreferences.getScaled(12);

    if (uiFontSize > 0) {
      UIManager.put("defaultFont", new FontUIResource(baseFamily, Font.PLAIN, uiFontSize));
    }
    UIManager.put("ToolTip.font", new FontUIResource(baseFamily, baseStyle, baseSize));
    UIManager.put("Tree.font", new FontUIResource(baseFamily, baseStyle, baseSize));
    UIManager.put("MenuItem.acceleratorFont",
        new FontUIResource(baseFamily, baseStyle, uiFontSize > 0 ? Math.max(10, baseSize - 1) : baseSize));
  }

  public static void applyModernUiStyling() {
    UIManager.put("Button.arc", 10);
    UIManager.put("Component.arc", 10);
    UIManager.put("TextComponent.arc", 8);
    UIManager.put("CheckBox.arc", 6);
    UIManager.put("TabbedPane.showTabSeparators", Boolean.TRUE);
    UIManager.put("ScrollBar.showButtons", Boolean.FALSE);
    UIManager.put("ScrollBar.thumbArc", 999);
    UIManager.put("ScrollBar.width", 10);
    UIManager.put("Tree.rowHeight", 24);
  }

  public static void applyAccentColor(String accentHex) {
    try {
      if (accentHex != null && !accentHex.isBlank()) {
        com.formdev.flatlaf.FlatLaf.setGlobalExtraDefaults(
            Collections.singletonMap("@accentColor", accentHex.trim()));
        final var c = Color.decode(accentHex.trim());
        UIManager.put("Component.focusColor", c);
      } else {
        com.formdev.flatlaf.FlatLaf.setGlobalExtraDefaults(Collections.emptyMap());
      }
    } catch (Throwable ignored) {
    }
  }

  public static void applyFontToOpenWindows(String appFont, int uiFontSize) {
    updateGlobalFont(appFont, uiFontSize);
    for (final var win : Window.getWindows()) {
      SwingUtilities.updateComponentTreeUI(win);
      applyFontRecursively(win, appFont, uiFontSize);
      win.revalidate();
      win.repaint();
    }
  }

  private static void applyFontRecursively(Component comp, String appFont, int uiFontSize) {
    final var hasFont = appFont != null && !appFont.isBlank();
    final var cur = comp.getFont();
    if (cur != null && (hasFont || uiFontSize > 0)) {
      final var family = hasFont ? appFont : cur.getFamily();
      final var style = hasFont && AppPreferences.getPreferredFontStyle(family) == Font.PLAIN
          ? Font.PLAIN
          : cur.getStyle();
      final var newSize = uiFontSize > 0 ? Math.max(10, uiFontSize + (cur.getSize() - 12)) : cur.getSize();
      if (!cur.getFamily().equals(family) || cur.getStyle() != style || cur.getSize() != newSize) {
        comp.setFont(new Font(family, style, newSize));
      }
    }
    if (comp instanceof JMenu menu) {
      for (final var item : menu.getMenuComponents()) {
        applyFontRecursively(item, appFont, uiFontSize);
      }
    }
    if (comp instanceof Container container) {
      for (final var child : container.getComponents()) {
        applyFontRecursively(child, appFont, uiFontSize);
      }
    }
  }
}
