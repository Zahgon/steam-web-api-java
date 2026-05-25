package com.lukaspradel.steamapi.webapi.request;

import java.util.Collections;
import java.util.Map;
import com.lukaspradel.steamapi.core.SteamApiRequest;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;

/**
 * Encapsulates a request to the Steam Web API with all its required and
 * optional properties.
 *
 * @author lpradel
 */
public class SteamWebApiRequest extends SteamApiRequest {

    private final SteamWebApiInterface apiInterface;

    private final SteamWebApiInterfaceMethod interfaceMethod;

    private final SteamWebApiVersion version;

    protected SteamWebApiRequest(SteamWebApiRequestBuilder builder) {
        super(builder.getParameters());
        this.apiInterface = builder.getInterface();
        this.interfaceMethod = builder.getInterfaceMethod();
        this.version = builder.getVersion();
    }

    public SteamWebApiInterface getApiInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SteamWebApiInterfaceMethod getInterfaceMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SteamWebApiVersion getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getResponseType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generic builder class to create instances of {@link SteamWebApiRequest}.
     * Consider using subclasses of this to create concrete requests for
     * covenience.
     *
     * @author lpradel
     */
    public static class SteamWebApiRequestBuilder {

        private final SteamWebApiInterface apiInterface;

        private final SteamWebApiInterfaceMethod interfaceMethod;

        private final SteamWebApiVersion version;

        private final Map<String, String> parameters;

        protected SteamWebApiRequestBuilder() {
            apiInterface = null;
            interfaceMethod = null;
            version = null;
            parameters = null;
        }

        protected SteamWebApiRequestBuilder(SteamWebApiInterface apiInterface, SteamWebApiInterfaceMethod interfaceMethod, SteamWebApiVersion version, Map<String, String> parameters) {
            this.apiInterface = apiInterface;
            this.interfaceMethod = interfaceMethod;
            this.version = version;
            this.parameters = parameters;
        }

        protected SteamWebApiInterface getInterface() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected SteamWebApiInterfaceMethod getInterfaceMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected SteamWebApiVersion getVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected Map<String, String> getParameters() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SteamWebApiRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
