package com.lukaspradel.steamapi.webapi.request.dota2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request Team info by team ID
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetTeamInfoByTeamID"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetTeamInfoByTeamID</a>
 * @author Pazus
 */
public class GetTeamInfoByTeamIDRequest extends SteamWebApiRequest {

    public GetTeamInfoByTeamIDRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetTeamInfoByTeamIDRequest}.
     *
     * @author Pazus
     */
    public static class GetTeamInfoByTeamIDRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private Long startAtTeamId;

        private Integer teamsRequested;

        public static final String REQUEST_PARAM_START_AT_TEAM_ID = "start_at_team_id ";

        public static final String REQUEST_PARAM_TEAMS_REQUESTED = "teams_requested";

        public GetTeamInfoByTeamIDRequestBuilder startAtTeamId(Long startAtTeamId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetTeamInfoByTeamIDRequestBuilder teamsRequested(Integer teamsRequested) {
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
        public GetTeamInfoByTeamIDRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
