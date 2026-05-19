package helpers;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class EvidencesHelper {

    private final String id;
    private String testExecutionDetailsLogFilePath;

    public EvidencesHelper() {
        this.id = UUID.randomUUID().toString();
    }

    public static byte[] pngBytesToJpgBytes(byte[] pngBytes) throws IOException {
        ByteArrayInputStream bais = new ByteArrayInputStream(pngBytes);
        BufferedImage bufferedImage = ImageIO.read(bais);

        BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
                bufferedImage.getHeight(),
                BufferedImage.TYPE_INT_RGB);
        newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(newBufferedImage, "JPG", baos);
        return baos.toByteArray();
    }

    public void createTestExecutionDetailsLogFile(String scenarioName) {
        try {
            testExecutionDetailsLogFilePath = Paths.get(ConfigFileReader.getEvidencesFolder(), scenarioName + ".txt").toString();
            File myObj = new File(testExecutionDetailsLogFilePath);
            myObj.createNewFile();

            FileWriter myWriter = new FileWriter(testExecutionDetailsLogFilePath);
            myWriter.write("CHAPTER01=00:00:00.000");
            myWriter.write("\nCHAPTER01NAME=Step 1 - SETUP");
            myWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addStepToTestExecutionDetailsLogFile(Integer stepNumber, String stepName, long nanoseconds) throws IOException {
        long minutes = TimeUnit.NANOSECONDS.toMinutes(nanoseconds);
        long seconds = TimeUnit.NANOSECONDS.toSeconds(nanoseconds) - TimeUnit.MINUTES.toSeconds(minutes);
        long millis = TimeUnit.NANOSECONDS.toMillis(nanoseconds) - TimeUnit.SECONDS.toMillis(seconds);

        var textToAppend = String.format("\nCHAPTER%02d=00:%02d:%02d.%03d", stepNumber, minutes, seconds, millis);
        textToAppend += String.format("\nCHAPTER%02dNAME=Step %s - %s", stepNumber, stepNumber, stepName);
        try {
            Files.write(Paths.get(testExecutionDetailsLogFilePath), textToAppend.getBytes(), StandardOpenOption.APPEND);
        } catch (NoSuchFileException e) {
            System.err.println("File not found: " + e.getMessage());
        }
    }

    public static void writeAllureEnvironmentFile() {
        try {
            Map<String, String> map = new HashMap<>();
            map.put("Hostname", InetAddress.getLocalHost().getHostName());
            map.put("Browsers", "[Chrome, Firefox, Edge]");
            map.put("Base.URL", ConfigFileReader.getWebDriverBaseUrl());

            String environmentPropertiesFilePath = Paths.get(System.getProperty("user.dir"), "target", "allure-results", "environment.properties").toString();
            File environmentPropertiesFile = new File(environmentPropertiesFilePath);
            if (!environmentPropertiesFile.getParentFile().exists()) {
                environmentPropertiesFile.getParentFile().mkdirs();
            }
            environmentPropertiesFile.createNewFile();

            FileWriter myWriter = new FileWriter(environmentPropertiesFilePath);
            map.forEach((k, v) -> {
                try {
                    myWriter.write(String.format("%s=%s \n", k, v));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            myWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
