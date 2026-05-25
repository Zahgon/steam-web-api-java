package com.lukaspradel.steamapi.webapi.request.dota2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request Dota 2 items
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetGameItems"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetGameItems</a>
 * @author Pazus
 */
public class GetGameItemsRequest extends SteamWebApiRequest {

    public GetGameItemsRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetGameItemsRequest}.
     *
     * @author Pazus
     */
    public static class GetGameItemsRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private String language;

        public static final String REQUEST_PARAM_LANGUAGE = "language";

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
        public GetGameItemsRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
