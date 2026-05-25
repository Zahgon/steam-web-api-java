package com.lukaspradel.steamapi.webapi.request.tf2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request Team Fortress 2 item schema overview
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetSchemaOverview"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetSchemaOverview</a>
 * @author Mihajlo Nesic
 */
public class GetSchemaOverviewRequest extends SteamWebApiRequest {

    public GetSchemaOverviewRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    public static class GetSchemaOverviewRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private String language;

        public static final String REQUEST_PARAM_LANGUAGE = "language";

        public GetSchemaOverviewRequestBuilder language(String language) {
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
        public GetSchemaOverviewRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
