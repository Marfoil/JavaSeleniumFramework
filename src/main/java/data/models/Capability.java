package data.models;

import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JsonProperty;

public class Capability {

    @JsonProperty("apiType")
    public String apiType;

    @JsonProperty("baseUrl")
    public String baseURL;
}
