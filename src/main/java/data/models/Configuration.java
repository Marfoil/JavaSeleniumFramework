package data.models;

import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collection;

public class Configuration {
    @JsonProperty("tag")
    public String tag;

    @JsonProperty("baseUrl")
    public String baseURL;

    @JsonProperty("selenoidUri")
    public String selenoidUri;

    @JsonProperty("webDriverType")
    public String webDriverType;

    @JsonProperty("browser")
    public String browser;

    @JsonProperty("browserVersion")
    public String browserVersion;

    @JsonProperty("resolution")
    public String resolution;

    @JsonProperty("deleteEvidencesForPassedTests")
    public Boolean deleteEvidencesForPassedTests;

    @JsonProperty("capabilities")
    public Collection<Capability> capabilities;

    @JsonProperty("downloadDataPath")
    public String downloadDataPath;

    @JsonProperty("outputDataPath")
    public String outputDataPath;
}
