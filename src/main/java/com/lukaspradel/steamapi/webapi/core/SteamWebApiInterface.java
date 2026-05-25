package com.lukaspradel.steamapi.webapi.core;

/**
 * Currently supported Steam Web API Interfaces as listed on Valve's Dev Wiki.
 *
 * @see <a
 *      href="https://developer.valvesoftware.com/wiki/Steam_Web_API">https://developer.valvesoftware.com/wiki/Steam_Web_API</a>
 *
 * @author lpradel
 */
public enum SteamWebApiInterface {

    I_STEAM_NEWS("ISteamNews"),
    I_PLAYER_SERVICE("IPlayerService"),
    I_STEAM_USER("ISteamUser"),
    I_STEAM_USER_STATS("ISteamUserStats"),
    I_ECON_DOTA2("IEconDOTA2_570"),
    I_DOTA2_MATCH("IDOTA2Match_570"),
    I_DOTA2_FANTASY("IDOTA2Fantasy_570"),
    I_ECON_TF2("IEconItems_440"),
    I_STEAM_APPS("ISteamApps"),
    I_STEAM_REMOTE_STORAGE("ISteamRemoteStorage");

    private final String apiInterface;

    private SteamWebApiInterface(String apiInterface) {
        this.apiInterface = apiInterface;
    }

    /**
     * Returns the interface associated with the given Web Api Interface method.
     *
     * @param interfaceMethod
     *            The Web API Interface method.
     * @return The interface associated with the given Web Api Interface method.
     */
    public static SteamWebApiInterface getInterfaceForMethod(SteamWebApiInterfaceMethod interfaceMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
