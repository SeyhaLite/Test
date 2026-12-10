/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim.util;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Registers bundled Khmer TrueType fonts and provides ordered font lists with Khmer-capable fonts
 * prioritized for easy selection.
 */
public final class KhmerFontSupport {
  public static final String DEFAULT_KHMER_FONT = "Noto Sans Khmer";
  private static final String KHMER_SAMPLE = "កខគឃងចឆជឈញដឋឌឍណតថទធនបផពភមយរលវសហឡអ";
  private static final String[] BUNDLED_FONT_PATHS = {
    "/resources/logisim/fonts/NotoSansKhmer-Regular.ttf",
    "/resources/logisim/fonts/NotoSansKhmer-Bold.ttf",
    "/resources/logisim/fonts/NotoSerifKhmer-Regular.ttf",
    "/resources/logisim/fonts/NotoSerifKhmer-Bold.ttf"
  };

  private static boolean fontsRegistered = false;
  private static volatile List<String> cachedOrderedFonts = null;

  private KhmerFontSupport() {}

  public static synchronized void registerBundledFonts() {
    if (fontsRegistered) {
      return;
    }
    fontsRegistered = true;
    final var ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    for (final var path : BUNDLED_FONT_PATHS) {
      try (InputStream stream = KhmerFontSupport.class.getResourceAsStream(path)) {
        if (stream != null) {
          final var font = Font.createFont(Font.TRUETYPE_FONT, stream);
          ge.registerFont(font);
        }
      } catch (FontFormatException | IOException ignored) {
        // Ignore individual font registration failures
      }
    }
  }

  public static boolean supportsKhmer(String fontFamily) {
    if (fontFamily == null || fontFamily.isBlank()) {
      return false;
    }
    final var font = new Font(fontFamily, Font.PLAIN, 12);
    return font.canDisplayUpTo(KHMER_SAMPLE) == -1;
  }

  public static List<String> getOrderedFontFamilies() {
    final var cached = cachedOrderedFonts;
    if (cached != null) {
      return cached;
    }
    registerBundledFonts();
    final var ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    final var allFamilies = ge.getAvailableFontFamilyNames();
    final Set<String> khmerFonts = new LinkedHashSet<>();
    final List<String> otherFonts = new ArrayList<>();

    // Prioritize bundled Khmer fonts first
    for (final var preferred : new String[] {"Noto Sans Khmer", "Noto Serif Khmer"}) {
      if (supportsKhmer(preferred)) {
        khmerFonts.add(preferred);
      }
    }

    for (final var family : allFamilies) {
      if (supportsKhmer(family)) {
        khmerFonts.add(family);
      } else {
        otherFonts.add(family);
      }
    }

    final var ordered = new ArrayList<String>(khmerFonts.size() + otherFonts.size());
    ordered.addAll(khmerFonts);
    ordered.addAll(otherFonts);
    final var result = Collections.unmodifiableList(ordered);
    cachedOrderedFonts = result;
    return result;
  }
}
