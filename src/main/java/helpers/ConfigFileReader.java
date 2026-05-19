package helpers;

import data.enums.drivers.ApiTypeEnum;
import data.enums.drivers.DriverTypeEnum;
import data.enums.drivers.WebDriverTypeEnum;
import data.models.Configuration;
import data.models.ConfigurationList;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

public final class ConfigFileReader {

    private static ConfigurationList configurationList;
    private static final String PROPERTY_FILE_PATH = "src//configurations//Configuration.json";

    private ConfigFileReader() {
        throw new IllegalStateException("Utility class");
    }

    public static ConfigurationList getConfiguration() {
        return configurationList;
    }

    public static void readConfiguration() {
        try {
            String text = Files.readString(Paths.get(PROPERTY_FILE_PATH));
            configurationList = Converter.fromJsonString(text);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getEvidencesFolder() {
        return Optional.ofNullable(configurationList.evidencesFolder).orElseThrow(
                () -> new NullPointerException("evidencesFolder not specified in the Configuration.json file."));
    }

    public static String getWebDriverBaseUrl() {
        String baseUrl = getWebDriverConfiguration().baseURL;
        return Optional.ofNullable(baseUrl).orElseThrow(
                () -> new NullPointerException("baseUrl not specified in the Configuration.json file for WebDriver."));
    }

    public static String getApiBaseUrl(ApiTypeEnum apiType) {
        Configuration apiConfiguration = configurationList.configurations.stream()
                .filter(p -> Objects.equals(p.tag.toLowerCase(Locale.ROOT), DriverTypeEnum.API.toString().toLowerCase(Locale.ROOT)))
                .findFirst().get();
        String baseUrl = apiConfiguration.capabilities.stream()
                .filter(x -> Objects.equals(x.apiType.toUpperCase(Locale.ROOT), apiType.toString().toUpperCase(Locale.ROOT)))
                .findFirst().get().baseURL;
        return Optional.ofNullable(baseUrl).orElseThrow(
                () -> new NullPointerException("baseUrl not specified in the Configuration.json file for API."));
    }

    public static String getSelenoidUri() {
        String selenoidUri = getWebDriverConfiguration().selenoidUri;
        return Optional.ofNullable(selenoidUri).orElseThrow(
                () -> new NullPointerException("selenoidUri not specified in the Configuration.json file."));
    }

    public static WebDriverTypeEnum getWebDriverType() {
        WebDriverTypeEnum webDriverType = WebDriverTypeEnum.valueOf(getWebDriverConfiguration().webDriverType.toUpperCase(Locale.ROOT));
        return Optional.of(webDriverType).orElseThrow(
                () -> new NullPointerException("webDriverType not specified in the Configuration.json file."));
    }

    public static Boolean getDeleteEvidencesForPassedTests() {
        Boolean deleteEvidences = getWebDriverConfiguration().deleteEvidencesForPassedTests;
        return Optional.of(deleteEvidences).orElseThrow(
                () -> new NullPointerException("deleteEvidencesForPassedTests not specified in the Configuration.json file."));
    }

    public static Configuration getWebDriverConfiguration() {
        return configurationList.configurations.stream()
                .filter(p -> Objects.equals(p.tag.toUpperCase(Locale.ROOT), DriverTypeEnum.WEB.toString())).findFirst().get();
    }

    public static String getDownloadDataPath() {
        String downloadPath = getWebDriverConfiguration().downloadDataPath;
        return Optional.ofNullable(downloadPath).orElseThrow(
                () -> new NullPointerException("downloadDataPath not specified in the Configuration.json file."));
    }

    public static String getOutputDataPath() {
        String outputPath = getWebDriverConfiguration().outputDataPath;
        return Optional.ofNullable(outputPath).orElseThrow(
                () -> new NullPointerException("Output Data path not specified in the Configuration.json file."));
    }

    public static Boolean isLocalExecution() {
        Boolean localExecution = configurationList.localExecution;
        return Optional.of(localExecution).orElseThrow(
                () -> new NullPointerException("localExecution not specified in the Configuration.json file."));
    }

    public static String getBrowser() {
        return System.getProperty("browser",
                Optional.ofNullable(getWebDriverConfiguration().browser).orElse("Chrome"));
    }

    public static String getBrowserVersion() {
        return System.getProperty("browserVersion",
                Optional.ofNullable(getWebDriverConfiguration().browserVersion).orElse(""));
    }

    public static String getResolution() {
        return System.getProperty("resolution",
                Optional.ofNullable(getWebDriverConfiguration().resolution).orElse("1920x1080"));
    }
}
