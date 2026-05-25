package com.lukaspradel.steamapi.webapi.request.dota2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;
import java.util.ArrayList;
import java.util.List;

/**
 * Steam Web API Request Matches History
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetMatchHistory"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetMatchHistory</a>
 * @author Pazus
 */
public class GetMatchHistoryRequest extends SteamWebApiRequest {

    public GetMatchHistoryRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Game mode filter for request type {@link GetMatchHistoryRequest}.
     *
     * @author Pazus
     */
    public enum GameMode {

        NONE(0),
        ALL_PICK(1),
        CAPITAINS_MODE(2),
        RANDOM_DRAFT(3),
        SINGLE_DRAFT(4),
        ALL_RANDOM(5),
        INTRO(6),
        DIRETIDE(7),
        REVERSE_CAPRAINS_MODE(8),
        THE_GREEVILING(9),
        TUTORIAL(10),
        MID_ONLY(11),
        LEAST_PLAYED(12),
        NEW_PLAYER_POOL(13),
        COMPEDIUM_MATCHMAKING(14),
        CAPTAINS_DRAFT(16);

        private final int gameMode;

        private GameMode(int gameMode) {
            this.gameMode = gameMode;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Game skill filter for request type {@link GetMatchHistoryRequest}.
     *
     * @author Pazus
     */
    public enum Skill {

        ANY(0), NORMAL(1), HIGH(2), VERY_HIGH(3);

        private final int skill;

        private Skill(int skill) {
            this.skill = skill;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetMatchDetailsRequest}.
     *
     * @author Pazus
     */
    public static class GetMatchHistoryRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        private List<String> heroIds = new ArrayList<>();

        private GameMode gameMode = null;

        private Skill skill = null;

        private Integer minPlayers;

        private String accountId;

        private String leagueId;

        private String startAtMatchId;

        private Integer matchesRequested;

        private String tournamentGamesOnly;

        public GetMatchHistoryRequestBuilder heroIdsFilter(List<String> heroIds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder gameMode(GameMode gameMode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder skill(Skill skill) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder minPlayers(Integer minPlayers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder accountId(String accountId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder leagueId(String leagueId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder startAtMatchId(String startAtMatchId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder matchesRequested(Integer matchesRequested) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetMatchHistoryRequestBuilder tournamentGamesOnly(boolean tournamentGamesOnly) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static final String REQUEST_PARAM_HERO_ID = "hero_id";

        public static final String REQUEST_PARAM_GAME_MODE = "game_mode";

        public static final String REQUEST_PARAM_SKILL = "skill";

        public static final String REQUEST_PARAM_MIN_PLAYERS = "min_players";

        public static final String REQUEST_PARAM_ACCOUNT_ID = "account_id";

        public static final String REQUEST_PARAM_LEAGUE_ID = "league_id";

        public static final String REQUEST_PARAM_START_AT_MATCH_ID = "start_at_match_id";

        public static final String REQUEST_PARAM_MATCHES_REQUESTED = "matches_requested";

        public static final String REQUEST_PARAM_TOURNAMENT_GAMES_ONLY = "tournament_games_only";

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
        public GetMatchHistoryRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
