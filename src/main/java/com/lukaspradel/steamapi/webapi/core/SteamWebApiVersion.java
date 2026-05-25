package com.lukaspradel.steamapi.webapi.core;

/**
 * Wraps the currently supported versions of the various Web API Interface
 * methods.
 *
 * @author lpradel
 */
public enum SteamWebApiVersion {

    VERSION_ONE("v0001"), VERSION_TWO("v0002");

    private final String version;

    private SteamWebApiVersion(String version) {
        this.version = version;
    }

    /**
     * Returns the most current version of the given Web API Interface method.
     *
     * @param interfaceMethod
     *            The Web API Interface method.
     * @return The most current version of the given Web API Interface method.
     */
    public static SteamWebApiVersion getCurrentVersionForWebApiInterfaceMethod(SteamWebApiInterfaceMethod interfaceMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
