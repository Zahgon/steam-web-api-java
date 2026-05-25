package com.lukaspradel.steamapi.webapi.request;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request GetGlobalAchievementPercentagesForApp
 *
 * @see <a href=
 *      "https://developer.valvesoftware.com/wiki/Steam_Web_API#GetGlobalAchievementPercentagesForApp_.28v0002.29"
 *      >https://developer.valvesoftware.com/wiki/Steam_Web_API#GetGlobalAchievementPercentagesForApp_.28v0002.29</a>
 * @author lpradel
 */
public class GetGlobalAchievementPercentagesForAppRequest extends SteamWebApiRequest {

    private GetGlobalAchievementPercentagesForAppRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetGlobalAchievementPercentagesForAppRequest}.
     *
     * @author lpradel
     */
    public static class GetGlobalAchievementPercentagesForAppRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private final Integer gameId;

        public static final String REQUEST_PARAM_GAME_ID = "gameid";

        public GetGlobalAchievementPercentagesForAppRequestBuilder(Integer gameId) {
            this.gameId = gameId;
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
        public GetGlobalAchievementPercentagesForAppRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
