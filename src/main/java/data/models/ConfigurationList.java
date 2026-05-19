package data.models;

import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collection;

public class ConfigurationList {

    @JsonProperty("configurations")
    public Collection<Configuration> configurations;

    @JsonProperty("evidencesFolder")
    public String evidencesFolder;

    @JsonProperty("downloadDataPath")
    public String downloadDataPath;

    @JsonProperty("localExecution")
    public Boolean localExecution;
}
