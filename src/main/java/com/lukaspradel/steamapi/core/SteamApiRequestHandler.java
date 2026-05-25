package com.lukaspradel.steamapi.core;

/**
 * Generic request handler for common properties of all APIs provided by Steam.
 *
 * @author lpradel
 */
public abstract class SteamApiRequestHandler {

    private static final String PROTOCOL_HTTPS = "https";

    private static final String PROTOCOL_HTTP = "http";

    private boolean useHttps;

    private String baseUrl;

    private String key;

    public SteamApiRequestHandler(boolean useHttps, String baseUrl, String key) {
        this.useHttps = useHttps;
        this.baseUrl = baseUrl;
        this.key = key;
    }

    public boolean isUseHttps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
