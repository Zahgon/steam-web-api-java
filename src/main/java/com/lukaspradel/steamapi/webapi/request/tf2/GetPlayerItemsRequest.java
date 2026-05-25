package com.lukaspradel.steamapi.webapi.request.tf2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request Team Fortress 2 inventory
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetPlayerItems"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetPlayerItems</a>
 * @author Mihajlo Nesic
 */
public class GetPlayerItemsRequest extends SteamWebApiRequest {

    public GetPlayerItemsRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    public static class GetPlayerItemsRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private String steamId;

        public static final String REQUEST_PARAM_STEAM_ID = "steamid";

        public GetPlayerItemsRequestBuilder(String steamId) {
            if (steamId == null || steamId.isEmpty()) {
                throw new IllegalArgumentException("You must supply Steam ID!");
            }
            this.steamId = steamId;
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
        public GetPlayerItemsRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
