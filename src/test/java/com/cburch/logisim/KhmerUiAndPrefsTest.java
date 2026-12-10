/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.cburch.logisim.gui.menu.HelpTargetResolver;
import com.cburch.logisim.prefs.AppPreferences;
import com.cburch.logisim.std.gates.GatesLibrary;
import com.cburch.logisim.std.io.DipSwitch;
import com.cburch.logisim.std.io.RgbLed;
import com.cburch.logisim.std.wiring.Pin;
import com.cburch.logisim.std.wiring.WiringLibrary;
import com.cburch.logisim.util.KhmerFontSupport;
import com.cburch.logisim.util.LocaleManager;
import com.cburch.logisim.util.NetworkGuard;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class KhmerUiAndPrefsTest {

  @Test
  void bundledKhmerFontsAreRegisteredAndOrderedFirst() {
    final var fonts = KhmerFontSupport.getOrderedFontFamilies();
    assertTrue(fonts.contains("Noto Sans Khmer"));
    assertTrue(fonts.contains("Noto Serif Khmer"));
    assertEquals("Noto Sans Khmer", fonts.get(0));
  }

  @Test
  void preferencesIncludeFontSizeAccentDevModeAndOfflineDefault() {
    assertNotNull(AppPreferences.APP_FONT_SIZE);
    assertNotNull(AppPreferences.UI_ACCENT_COLOR);
    assertNotNull(AppPreferences.DEV_MODE);
    assertNotNull(AppPreferences.ALLOW_INTERNET_ACCESS);

    final var prevInternet = AppPreferences.ALLOW_INTERNET_ACCESS.get();
    try {
      AppPreferences.ALLOW_INTERNET_ACCESS.set(false);
      assertFalse(NetworkGuard.isInternetAllowed());
    } finally {
      AppPreferences.ALLOW_INTERNET_ACCESS.set(prevInternet);
    }
  }

  @Test
  void networkGuardBlocksExternalTrafficWhenOfflineAndAllowsLocalhost() throws Exception {
    final var prevInternet = AppPreferences.ALLOW_INTERNET_ACCESS.get();
    try {
      AppPreferences.ALLOW_INTERNET_ACCESS.set(false);
      NetworkGuard.install();

      assertTrue(NetworkGuard.isLocalUri(new URI("http://localhost:8080/test")));
      assertTrue(NetworkGuard.isLocalUri(new URI("http://127.0.0.1/test")));
      assertTrue(NetworkGuard.isLocalUri(new URI("file:///tmp/doc.html")));
      assertFalse(NetworkGuard.isLocalUri(new URI("https://github.com/logisim-evolution")));

      final var proxies = ProxySelector.getDefault().select(new URI("https://example.com"));
      assertEquals(1, proxies.size());
      assertEquals(Proxy.Type.HTTP, proxies.get(0).type());
      final var addr = (InetSocketAddress) proxies.get(0).address();
      assertEquals(0, addr.getPort());
    } finally {
      AppPreferences.ALLOW_INTERNET_ACCESS.set(prevInternet);
    }
  }

  @Test
  void localeManagerSupportsRuntimeOverridesAndEnglishReference() {
    final var gui = new LocaleManager("resources/logisim", "gui");
    final var original = gui.get("saveOption");
    try {
      LocaleManager.setRuntimeOverride("gui", "saveOption", "រក្សាទុក-តេស្ត");
      assertEquals("រក្សាទុក-តេស្ត", gui.get("saveOption"));
      assertEquals("Save", gui.getEnglish("saveOption"));
    } finally {
      LocaleManager.clearRuntimeOverrides();
    }
    assertEquals(original, gui.get("saveOption"));
  }

  @Test
  void helpTargetResolverMapsStandardComponentsAndLibraries() {
    final var gatesLib = new GatesLibrary();
    final var wiringLib = new WiringLibrary();
    assertEquals("wiring_pin", HelpTargetResolver.resolveTarget(Pin.FACTORY));
    assertEquals("gates_not", HelpTargetResolver.resolveTarget(gatesLib.getTool("NOT Gate")));
    assertEquals("io_DIP", HelpTargetResolver.resolveTarget(new DipSwitch()));
    assertEquals("io_ledRGB", HelpTargetResolver.resolveTarget(new RgbLed()));
    assertEquals("wiring", HelpTargetResolver.resolveTarget(wiringLib));
    assertEquals("gates", HelpTargetResolver.resolveTarget(gatesLib));
  }

  @Test
  void effectiveUiFontSizeDefaultsToReadableSizeForKhmer() {
    final var prevSize = AppPreferences.APP_FONT_SIZE.get();
    final var prevLocale = LocaleManager.getLocale();
    try {
      LocaleManager.setLocale(Locale.forLanguageTag("km"));
      AppPreferences.APP_FONT_SIZE.set(0);
      assertEquals(AppPreferences.DEFAULT_KHMER_UI_FONT_SIZE, AppPreferences.getEffectiveUiFontSize());

      AppPreferences.APP_FONT_SIZE.set(18);
      assertEquals(18, AppPreferences.getEffectiveUiFontSize());
    } finally {
      AppPreferences.APP_FONT_SIZE.set(prevSize);
      LocaleManager.setLocale(prevLocale);
    }
  }
}
