package com.lukaspradel.steamapi.webapi.request.dota2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;
import java.util.Date;

/**
 * Steam Web API Request Fantasy Player Stats
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetFantasyPlayerStats"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetFantasyPlayerStats</a>
 * @author Pazus
 */
public class GetFantasyPlayerStatsRequest extends SteamWebApiRequest {

    public GetFantasyPlayerStatsRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetFantasyPlayerStatsRequest}.
     *
     * @author Pazus
     */
    public static class GetFantasyPlayerStatsRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private final String fantasyLeagueID;

        private Long startTime;

        private Long endTime;

        private String matchId;

        private Integer seriesID;

        private String playerAccountID;

        public static final String REQUEST_PARAM_FANTASY_LEAGUE_ID = "FantasyLeagueID";

        public static final String REQUEST_PARAM_START_TIME = "StartTime";

        public static final String REQUEST_PARAM_END_TIME = "EndTime";

        public static final String REQUEST_PARAM_MATCH_ID = "matchid";

        public static final String REQUEST_PARAM_SERIES_ID = "SeriesID";

        public static final String REQUEST_PARAM_PLAYER_ACCOUNT_ID = "PlayerAccountID";

        public GetFantasyPlayerStatsRequestBuilder(String fantasyLeagueID) {
            this.fantasyLeagueID = fantasyLeagueID;
        }

        public GetFantasyPlayerStatsRequestBuilder startTime(Date startTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetFantasyPlayerStatsRequestBuilder endTime(Date endTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetFantasyPlayerStatsRequestBuilder matchId(String matchId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetFantasyPlayerStatsRequestBuilder seriesID(Integer seriesID) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetFantasyPlayerStatsRequestBuilder playerAccountID(String playerAccountID) {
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
        public GetFantasyPlayerStatsRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
