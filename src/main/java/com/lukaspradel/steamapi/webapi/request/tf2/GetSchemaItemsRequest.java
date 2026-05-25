package com.lukaspradel.steamapi.webapi.request.tf2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request Team Fortress 2 item schema
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetSchemaItems"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetSchemaItems</a>
 * @author Mihajlo Nesic
 */
public class GetSchemaItemsRequest extends SteamWebApiRequest {

    public GetSchemaItemsRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    public static class GetSchemaItemsRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private String language;

        private Integer start;

        public static final String REQUEST_PARAM_LANGUAGE = "language";

        public static final String REQUEST_PARAM_START = "start";

        public GetSchemaItemsRequestBuilder language(String language) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetSchemaItemsRequestBuilder start(Integer start) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected SteamWebApiVersion getVersion() {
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
        public GetSchemaItemsRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
