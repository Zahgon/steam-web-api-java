package com.lukaspradel.steamapi.webapi.request;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * @author 41zu
 */
public class ResolveVanityUrlRequest extends SteamWebApiRequest {

    /**
     * Steam Web API Request ResolveVanityURL
     *
     * @param builder The request builder
     * @see <a href=
     *      "https://partner.steamgames.com/doc/webapi/ISteamUser#ResolveVanityURL"
     *      >https://partner.steamgames.com/doc/webapi/ISteamUser#ResolveVanityURL</a>
     */
    protected ResolveVanityUrlRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    public static class ResolveVanityUrlRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        public static final String REQUEST_PARAM_VANITY_URL = "vanityurl";

        public static final String REQUEST_PARAM_URL_TYPE = "url_type";

        private final String vanityUrl;

        private Integer urlType;

        /**
         * @param vanityUrl The vanity URL to get a SteamID for (Can simply be the Steam user name) (NOT NULL)
         */
        public ResolveVanityUrlRequestBuilder(String vanityUrl) {
            // Validate parameter, otherwise the wrong SteamID gets returned
            if (vanityUrl == null) {
                throw new IllegalArgumentException("vanityUrl must be NOT null");
            }
            this.vanityUrl = vanityUrl;
        }

        /**
         * @param urlType The type of vanity URL<br>1 (default): Individual profile<br>2: Group<br>3: Official game group
         * @return The request builder
         */
        public ResolveVanityUrlRequestBuilder urlType(Integer urlType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected SteamWebApiInterface getInterface() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected SteamWebApiInterfaceMethod getInterfaceMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected SteamWebApiVersion getVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolveVanityUrlRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
