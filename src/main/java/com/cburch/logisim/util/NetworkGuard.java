/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim.util;

import static com.cburch.logisim.gui.Strings.S;

import com.cburch.logisim.prefs.AppPreferences;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Offline-first network permission guard. Blocks external internet connections unless the user has
 * enabled internet access in Settings or approves a floating permission prompt.
 */
public final class NetworkGuard {
  private static volatile boolean installed = false;

  private NetworkGuard() {}

  public static synchronized void install() {
    if (installed) {
      return;
    }
    installed = true;
    final var systemDefault = ProxySelector.getDefault();
    ProxySelector.setDefault(
        new ProxySelector() {
          @Override
          public List<Proxy> select(URI uri) {
            if (isLocalUri(uri) || isInternetAllowed()) {
              return systemDefault != null
                  ? systemDefault.select(uri)
                  : List.of(Proxy.NO_PROXY);
            }
            // Route external connections to an unreachable local sink when offline mode is active.
            return List.of(
                new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", 0)));
          }

          @Override
          public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
            if (systemDefault != null && isInternetAllowed()) {
              systemDefault.connectFailed(uri, sa, ioe);
            }
          }
        });
  }

  public static boolean isInternetAllowed() {
    return Boolean.TRUE.equals(AppPreferences.ALLOW_INTERNET_ACCESS.get());
  }

  public static boolean isLocalUri(URI uri) {
    if (uri == null) {
      return true;
    }
    final var scheme = uri.getScheme();
    if ("file".equalsIgnoreCase(scheme) || "jar".equalsIgnoreCase(scheme)) {
      return true;
    }
    final var host = uri.getHost();
    if (host == null || host.isBlank()) {
      return true;
    }
    return "localhost".equalsIgnoreCase(host)
        || "127.0.0.1".equals(host)
        || "::1".equals(host);
  }

  /**
   * Checks internet permission, showing a quick floating prompt if internet access is currently
   * disabled in Settings.
   */
  public static boolean requestPermission(Component parent, String actionDesc, String target) {
    if (isInternetAllowed()) {
      return true;
    }
    if (GraphicsEnvironment.isHeadless()) {
      return false;
    }
    final var options =
        new String[] {
          S.get("networkAllowOnce"), S.get("networkAlwaysAllow"), S.get("networkBlockBtn")
        };
    final var message = S.get("networkPromptMessage", actionDesc, target);
    final var choice =
        JOptionPane.showOptionDialog(
            parent,
            message,
            S.get("networkPromptTitle"),
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.WARNING_MESSAGE,
            null,
            options,
            options[2]);
    if (choice == 0) {
      return true;
    }
    if (choice == 1) {
      AppPreferences.ALLOW_INTERNET_ACCESS.set(true);
      return true;
    }
    return false;
  }

  public static void openExternalUrl(Component parent, URI uri) {
    if (uri == null) {
      return;
    }
    if (!requestPermission(parent, S.get("networkOpenLinkAction"), uri.toString())) {
      return;
    }
    try {
      if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
        Desktop.getDesktop().browse(uri);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
