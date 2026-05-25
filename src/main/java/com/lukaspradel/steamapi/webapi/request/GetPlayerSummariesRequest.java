package com.lukaspradel.steamapi.webapi.request;

import java.util.List;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request GetPlayerSummaries
 *
 * @see <a href=
 *      "https://developer.valvesoftware.com/wiki/Steam_Web_API#GetPlayerSummaries_.28v0002.29"
 *      >https://developer.valvesoftware.com/wiki/Steam_Web_API#GetPlayerSummaries_.28v0002.29</a>
 * @author lpradel
 */
public class GetPlayerSummariesRequest extends SteamWebApiRequest {

    private GetPlayerSummariesRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetPlayerSummariesRequest}.
     *
     * @author lpradel
     */
    public static class GetPlayerSummariesRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private final List<String> steamIds;

        public static final String REQUEST_PARAM_STEAM_IDS = "steamids";

        public GetPlayerSummariesRequestBuilder(List<String> steamIds) {
            if (steamIds.isEmpty()) {
                throw new IllegalArgumentException("You must supply at least 1 Steam ID!");
            }
            this.steamIds = steamIds;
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
        public GetPlayerSummariesRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
