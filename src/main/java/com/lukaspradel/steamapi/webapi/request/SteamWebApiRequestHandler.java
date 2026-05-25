package com.lukaspradel.steamapi.webapi.request;

import com.lukaspradel.steamapi.core.SteamApiRequestHandler;
import com.lukaspradel.steamapi.core.exception.SteamApiException;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Map;
import java.util.stream.Stream;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.stream.Collectors.joining;

public class SteamWebApiRequestHandler extends SteamApiRequestHandler {

    public SteamWebApiRequestHandler(boolean useHttps, String baseUrl, String key) {
        super(useHttps, baseUrl, key);
    }

    public String getWebApiResponse(SteamWebApiRequest request) throws SteamApiException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    URI getRequestUrl(SteamWebApiRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getRequestPath(SteamWebApiRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getRequestQuery(Map<String, String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    URI getRequestUri(String scheme, String host, String path, String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getWebApiResponse(URI requestUrl) throws SteamApiException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    HttpClient getHttpClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
