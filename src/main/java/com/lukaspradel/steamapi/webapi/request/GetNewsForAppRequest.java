package com.lukaspradel.steamapi.webapi.request;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request GetNewsForApp
 *
 * @see <a href=
 *      "https://developer.valvesoftware.com/wiki/Steam_Web_API#GetNewsForApp_.28v0002.29"
 *      >https://developer.valvesoftware.com/wiki/Steam_Web_API#GetNewsForApp_.28v0002.29</a>
 * @author lpradel
 */
public class GetNewsForAppRequest extends SteamWebApiRequest {

    private GetNewsForAppRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetNewsForAppRequest}.
     *
     * @author lpradel
     */
    public static class GetNewsForAppRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private final Integer appId;

        private Integer count;

        private Integer maxLength;

        public static final String REQUEST_PARAM_APP_ID = "appid";

        public static final String REQUEST_PARAM_COUNT = "count";

        public static final String REQUEST_PARAM_MAX_LENGTH = "maxlength";

        public GetNewsForAppRequestBuilder(Integer appId) {
            this.appId = appId;
        }

        public GetNewsForAppRequestBuilder count(Integer count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetNewsForAppRequestBuilder maxLength(Integer maxLength) {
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
        public GetNewsForAppRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
