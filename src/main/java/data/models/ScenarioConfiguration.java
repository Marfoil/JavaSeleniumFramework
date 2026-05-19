package data.models;

import data.enums.drivers.BrowserTypeEnum;
import lombok.Builder;

@Builder
public class ScenarioConfiguration {

    public BrowserTypeEnum browserType;
    public String browserVersion;
    public String resolution;
    public String testName;
}
