package com.lukaspradel.steamapi.webapi.request.builders;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest;
import com.lukaspradel.steamapi.webapi.request.SteamWebApiRequest.SteamWebApiRequestBuilder;

/**
 * Skeleton of {@link SteamWebApiRequestBuilder} that holds (common) request
 * parameters and implements shared instantiation of {@link SteamWebApiRequest}.
 *
 * @author lpradel
 */
public abstract class AbstractSteamWebApiRequestBuilder extends SteamWebApiRequestBuilder {

    protected Map<String, String> parameters = new HashMap<String, String>();

    static final String REQUEST_PARAM_FORMAT = "format";

    static final String REQUEST_PARAM_FORMAT_JSON = "json";

    public AbstractSteamWebApiRequestBuilder() {
        parameters.put(REQUEST_PARAM_FORMAT, REQUEST_PARAM_FORMAT_JSON);
    }

    public abstract SteamWebApiRequest buildRequest();

    protected void addParameter(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addParameter(String name, Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addParameter(String name, Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds List-parameter as comma-separated strings
     *
     * @param name
     *            Name of the List-parameter
     * @param valueList
     *            List of the comma-separated strings
     */
    protected void addListParameter(String name, List<String> valueList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds Array-parameter as comma-separated array-strings. For example, an
     * array parameter by the name of "param" with the values "val1, val2" would
     * be written as "param[0]=val1,param[1]=val2".
     *
     * @param name
     *            Name of the Array-parameter
     * @param valueList
     *            List of the comma-separated strings
     */
    protected void addArrayParameter(String name, List<String> valueList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
