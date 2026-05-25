package com.lukaspradel.steamapi.webapi.request.dota2;

import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterface;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiInterfaceMethod;
import com.lukaspradel.steamapi.webapi.core.SteamWebApiVersion;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.builders.AbstractSteamWebApiRequestBuilder;

/**
 * Steam Web API Request GetHeroes
 *
 * @see <a href=
 *      "https://wiki.teamfortress.com/wiki/WebAPI/GetHeroes"
 *      >https://wiki.teamfortress.com/wiki/WebAPI/GetHeroes</a>
 * @author Pazus
 */
public class GetHeroesRequest extends SteamWebApiRequest {

    private GetHeroesRequest(SteamWebApiRequestBuilder builder) {
        super(builder);
    }

    /**
     * Builder object to create instances of {@link SteamWebApiRequest} for
     * request type {@link GetHeroesRequest}.
     *
     * @author Pazus
     */
    public static class GetHeroesRequestBuilder extends AbstractSteamWebApiRequestBuilder {

        /**
         * ISO639-1 language code
         * @see <a href="https://en.wikipedia.org/wiki/List_of_ISO_639-1_codes">https://en.wikipedia.org/wiki/List_of_ISO_639-1_codes</a>
         *
         * @author Pazus
         */
        private String language;

        private Boolean itemizedonly;

        public static final String REQUEST_PARAM_LANGUAGE = "language";

        public static final String REQUEST_PARAM_ITEMIZEDONLY = "itemizedonly";

        public GetHeroesRequestBuilder language(String language) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GetHeroesRequestBuilder itemizedonly(Boolean itemizedonly) {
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
        public GetHeroesRequest buildRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
