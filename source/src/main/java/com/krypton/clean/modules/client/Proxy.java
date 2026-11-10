package com.krypton.clean.modules.client;

import com.krypton.clean.modules.Category;
import com.krypton.clean.modules.Module;
import com.krypton.clean.settings.*;
import com.krypton.clean.util.Timer;

import java.util.Locale;

/**
 * Krypton module: Proxy
 * Original class: dev.krypton.5g
 * Category: Client
 *
 * Validates and holds the SOCKS configuration. The stub API has no socket
 * factory hook, so this module exposes the resolved endpoint and validation
 * state instead of replacing the game's transport.
 * Confidence: inferred
 */
public final class Proxy extends Module {
    // The hostname or IP address of the proxy server.
    private final TextSetting host = new TextSetting("Host", "");
    // The port of the proxy server (1-65535).
    private final TextSetting port = new TextSetting("Port", "");
    // The SOCKS protocol version to use.
    private final ModeSetting type = new ModeSetting("Type", "Default", "Default");
    // Username for proxy authentication (optional).
    private final TextSetting username = new TextSetting("Username", "");
    // Password for proxy authentication (SOCKS5 only, optional).
    private final TextSetting password = new TextSetting("Password", "");

    private static final int DEFAULT_PORT = 1080;
    private static final long VALIDATION_INTERVAL_MS = 1_000L;

    private final Timer validationTimer = new Timer();
    private boolean proxyActive;
    private boolean configured;
    private String resolvedHost = "";
    private int resolvedPort = DEFAULT_PORT;
    private String protocol = "SOCKS5";
    private String lastError = "";
    private String lastSignature = "";

    public Proxy() {
        super("Proxy", "Routes your Minecraft connection through a SOCKS proxy server.", Category.CLIENT);
        registerSettings(host, port, type, username, password);
    }

    @Override
    public void onEnable() {
        proxyActive = true;
        validate();
        validationTimer.reset();
    }

    @Override
    public void onDisable() {
        proxyActive = false;
    }

    @Override
    public void onWorldLeave() {
        if (isEnabled()) {
            validate();
        }
    }

    @Override
    public void onTick() {
        if (!isEnabled()) {
            return;
        }

        String signature = signature();
        if (!signature.equals(lastSignature) || validationTimer.hasElapsed(VALIDATION_INTERVAL_MS)) {
            validate();
            validationTimer.reset();
        }
    }

    public boolean isProxyActive() {
        return isEnabled() && proxyActive;
    }

    public boolean isConfigured() {
        return configured;
    }

    public String getResolvedHost() {
        return resolvedHost;
    }

    public int getResolvedPort() {
        return resolvedPort;
    }

    public String getProtocol() {
        return protocol;
    }

    public String getEndpoint() {
        if (!configured) {
            return "";
        }
        if (resolvedHost.indexOf(':') >= 0 && !resolvedHost.startsWith("[")) {
            return "[" + resolvedHost + "]:" + resolvedPort;
        }
        return resolvedHost + ":" + resolvedPort;
    }

    public String getLastError() {
        return lastError;
    }

    public boolean usesAuthentication() {
        return !value(username.get()).isEmpty();
    }

    public String getUsername() {
        return value(username.get());
    }

    public String getMaskedPassword() {
        return value(password.get()).isEmpty() ? "" : "********";
    }

    public String getStatusText() {
        if (!isEnabled()) {
            return "Proxy disabled";
        }
        if (!configured) {
            return lastError.isEmpty() ? "Proxy not configured" : "Proxy error: " + lastError;
        }
        return "Proxy " + protocol + " " + getEndpoint();
    }

    private void validate() {
        lastSignature = signature();

        String rawHost = value(host.get());
        String rawPort = value(port.get());
        if (rawHost.isEmpty()) {
            configured = false;
            resolvedHost = "";
            resolvedPort = DEFAULT_PORT;
            lastError = "Host is required";
            return;
        }

        String scheme = "";
        String hostValue = rawHost;
        int schemeIndex = hostValue.indexOf("://");
        if (schemeIndex >= 0) {
            scheme = hostValue.substring(0, schemeIndex).toLowerCase(Locale.ROOT);
            hostValue = hostValue.substring(schemeIndex + 3);
        }
        while (hostValue.endsWith("/")) {
            hostValue = hostValue.substring(0, hostValue.length() - 1);
        }
        if (hostValue.isEmpty() || !isValidHost(hostValue)) {
            configured = false;
            resolvedHost = "";
            resolvedPort = DEFAULT_PORT;
            lastError = "Invalid proxy host";
            return;
        }

        int portValue = DEFAULT_PORT;
        if (!rawPort.isEmpty()) {
            try {
                portValue = Integer.parseInt(rawPort);
            } catch (NumberFormatException exception) {
                portValue = -1;
            }
        }
        if (portValue < 1 || portValue > 65535) {
            configured = false;
            resolvedHost = "";
            resolvedPort = DEFAULT_PORT;
            lastError = "Port must be between 1 and 65535";
            return;
        }

        resolvedHost = hostValue;
        resolvedPort = portValue;
        protocol = detectProtocol(scheme);
        configured = true;
        lastError = "";
    }

    private String detectProtocol(String scheme) {
        if (scheme.contains("4")) {
            return "SOCKS4";
        }
        if (scheme.contains("5")) {
            return "SOCKS5";
        }

        String mode = value(type.get()).toLowerCase(Locale.ROOT);
        if (mode.contains("4") && !mode.contains("5")) {
            return "SOCKS4";
        }
        return "SOCKS5";
    }

    private String signature() {
        return value(host.get()) + '\u0000'
                + value(port.get()) + '\u0000'
                + value(type.get()) + '\u0000'
                + value(username.get()) + '\u0000'
                + value(password.get());
    }

    private static boolean isValidHost(String candidate) {
        for (int index = 0; index < candidate.length(); index++) {
            char character = candidate.charAt(index);
            boolean allowed = (character >= 'a' && character <= 'z')
                    || (character >= 'A' && character <= 'Z')
                    || (character >= '0' && character <= '9')
                    || character == '.'
                    || character == '-'
                    || character == ':'
                    || character == '_'
                    || character == '['
                    || character == ']';
            if (!allowed) {
                return false;
            }
        }
        return true;
    }

    private static String value(String text) {
        return text == null ? "" : text.trim();
    }
}
