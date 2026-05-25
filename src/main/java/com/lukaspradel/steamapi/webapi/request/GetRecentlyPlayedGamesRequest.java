package com.lukaspradel.steamapi.webapi.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiServiceRequestBuilder;

/**
 * Steam Web API Request GetRecentlyPlayedGames
 *
 * @see <a href=
 *      "https://developer.valvesoftware.com/wiki/Steam_Web_API#GetRecentlyPlayedGames_.28v0001.29"
 *      >https://developer.valvesoftware.com/wiki/Steam_Web_API#GetRecentlyPlayedGames_.28v0001.29</a>
 * @author lpradel
 */
public class GetRecentlyPlayedGamesRequest extends SteamWebApiRequest {

    private GetRecentlyPlayedGamesRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * The service parameter instance of {@link SteamWebApiServiceParameter} for
     * {@link GetRecentlyPlayedGamesRequest}.
     *
     * @author lpradel
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class GetRecentlyPlayedGamesRequestServiceParameter extends SteamWebApiServiceParameter {

        private String steamId;

        private Integer count;

        @JsonProperty(GetRecentlyPlayedGamesRequestBuilder.REQUEST_PARAM_STEAM_ID)
        public String getSteamId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty(GetRecentlyPlayedGamesRequestBuilder.REQUEST_PARAM_COUNT)
        public Integer getCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSteamId(String steamId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCount(Integer count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetRecentlyPlayedGamesRequest}.
     *
     * @author lpradel
     */
    public static class GetRecentlyPlayedGamesRequestBuilder extends AbstractSteamWebApiServiceRequestBuilder {

        private final String steamId;

        private Integer count;

        public static final String REQUEST_PARAM_STEAM_ID = "steamid";

        public static final String REQUEST_PARAM_COUNT = "count";

        public GetRecentlyPlayedGamesRequestBuilder(String steamId) {
            this.steamId = steamId;
        }

        public GetRecentlyPlayedGamesRequestBuilder count(Integer count) {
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
        public GetRecentlyPlayedGamesRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
