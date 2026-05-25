package com.lukaspradel.steamapi.webapi.request.builders;

import com.lukaspradel.steamapi.webapi.request.*;
import com.lukaspradel.steamapi.webapi.request.GetFriendListRequest.GetFriendListRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetFriendListRequest.Relationship;
import com.lukaspradel.steamapi.webapi.request.GetGlobalAchievementPercentagesForAppRequest.GetGlobalAchievementPercentagesForAppRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetGlobalStatsForGameRequest.GetGlobalStatsForGameRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetNewsForAppRequest.GetNewsForAppRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetOwnedGamesRequest.GetOwnedGamesRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetPlayerAchievementsRequest.GetPlayerAchievementsRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetPlayerBansRequest.GetPlayerBansRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetPlayerSummariesRequest.GetPlayerSummariesRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetRecentlyPlayedGamesRequest.GetRecentlyPlayedGamesRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetSchemaForGameRequest.GetSchemaForGameRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.GetUserStatsForGameRequest.GetUserStatsForGameRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.IsPlayingSharedGameRequest.IsPlayingSharedGameRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.ResolveVanityUrlRequest.ResolveVanityUrlRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetFantasyPlayerStatsRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetFantasyPlayerStatsRequest.GetFantasyPlayerStatsRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetGameItemsRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetGameItemsRequest.GetGameItemsRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetHeroesRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetHeroesRequest.GetHeroesRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetLeagueListingRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetLeagueListingRequest.GetLeagueListingRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetLiveLeagueGamesRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetLiveLeagueGamesRequest.GetLiveLeagueGamesRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetMatchDetailsRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetMatchDetailsRequest.GetMatchDetailsRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetMatchHistoryBySequenceNumRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetMatchHistoryBySequenceNumRequest.GetMatchHistoryBySequenceNumRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetMatchHistoryRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetMatchHistoryRequest.GetMatchHistoryRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetPlayerOfficialInfoRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetPlayerOfficialInfoRequest.GetPlayerOfficialInfoRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetProPlayerListRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetProPlayerListRequest.GetProPlayerListRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.dota2.GetTeamInfoByTeamIDRequest;
import com.lukaspradel.steamapi.webapi.request.dota2.GetTeamInfoByTeamIDRequest.GetTeamInfoByTeamIDRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.tf2.GetPlayerItemsRequest;
import com.lukaspradel.steamapi.webapi.request.tf2.GetPlayerItemsRequest.GetPlayerItemsRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.tf2.GetSchemaItemsRequest;
import com.lukaspradel.steamapi.webapi.request.tf2.GetSchemaItemsRequest.GetSchemaItemsRequestBuilder;
import com.lukaspradel.steamapi.webapi.request.tf2.GetSchemaOverviewRequest;
import java.util.Date;
import java.util.List;

/**
 * Convenience class to create instances of {@link SteamWebApiRequest}.
 * Alternatively use the *RequestBuilder builders.
 *
 * @author lpradel
 */
public abstract class SteamWebApiRequestFactory {

    public static GetNewsForAppRequest createGetNewsForAppRequest(int appId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetNewsForAppRequest createGetNewsForAppRequest(int appId, int count, int maxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetGlobalAchievementPercentagesForAppRequest createGetGlobalAchievementPercentagesForAppRequest(int gameId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetGlobalStatsForGameRequest createGetGlobalStatsForGameRequest(int gameId, int count, List<String> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetPlayerSummariesRequest createGetPlayerSummariesRequest(List<String> steamIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetFriendListRequest createGetFriendListRequest(String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetFriendListRequest createGetFriendListRequest(String steamId, Relationship relationship) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetPlayerAchievementsRequest createGetPlayerAchievementsRequest(int appId, String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetPlayerAchievementsRequest createGetPlayerAchievementsRequest(int appId, String steamId, String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetUserStatsForGameRequest createGetUserStatsForGameRequest(int appId, String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetUserStatsForGameRequest createGetUserStatsForGameRequest(int appId, String steamId, String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetOwnedGamesRequest createGetOwnedGamesRequest(String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetOwnedGamesRequest createGetOwnedGamesRequest(String steamId, boolean includeAppInfo, boolean includePlayedFreeGames, List<Integer> appIdsFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetRecentlyPlayedGamesRequest createGetRecentlyPlayedGamesRequest(String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetRecentlyPlayedGamesRequest createGetRecentlyPlayedGamesRequest(String steamId, Integer count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IsPlayingSharedGameRequest createIsPlayingSharedGameRequest(String steamId, Integer appIdPlaying) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetSchemaForGameRequest createGetSchemaForGameRequest(Integer appId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetPlayerBansRequest createGetPlayerBansRequest(List<String> steamIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetGameItemsRequest createGetGameItemsRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetHeroesRequest createGetHeroesRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetLeagueListingRequest createGetLeagueListingRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetLiveLeagueGamesRequest createGetLiveLeagueGamesRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetMatchDetailsRequest createGetMatchDetailsRequest(String matchId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetMatchHistoryBySequenceNumRequest createGetMatchHistoryBySequenceNumRequest(Long startAtMatchSeqMum, Integer matchesRequested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetMatchHistoryRequest createGetMatchHistoryRequest(String accountId, GetMatchHistoryRequest.GameMode gameMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetTeamInfoByTeamIDRequest createGetTeamInfoByTeamIDRequest(Long teamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetFantasyPlayerStatsRequest createGetFantasyPlayerStatsRequest(String fantasyLeagueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetFantasyPlayerStatsRequest createGetFantasyPlayerStatsRequest(String fantasyLeagueId, Date startTime, Date endTime, String playerAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetFantasyPlayerStatsRequest createGetFantasyPlayerStatsRequest(String fantasyLeagueId, Integer seriesId, String playerAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetFantasyPlayerStatsRequest createGetFantasyPlayerStatsRequest(String fantasyLeagueId, String matchId, String playerAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetPlayerOfficialInfoRequest createGetPlayerOfficialInfoRequest(String accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetProPlayerListRequest createGetProPlayerListRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetAppListRequest createGetAppListRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param vanityUrl The vanity URL to get a SteamID for (Can simply be the Steam user name) (NOT NULL)
     * @param urlType The type of vanity URL<br>1 (default): Individual profile<br>2: Group<br>3: Official game group
     * @return The request
     */
    public static ResolveVanityUrlRequest createResolveVanityUrlRequest(String vanityUrl, Integer urlType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetPlayerItemsRequest createGetPlayerItemsRequest(String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetSchemaItemsRequest createGetSchemaItemsRequest(String language, Integer start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetSchemaOverviewRequest createGetSchemaOverviewRequest(String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetUGCFileDetailsRequest createGetUGCFileDetailsRequest(Long ugcId, Integer appId, String steamId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
