package helpers;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import ru.yandex.qatools.ashot.coordinates.WebDriverCoordsProvider;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.NoSuchElementException;

public final class ImageComparisonHelper {

    private static final String repositoryPath = Paths.get("").toAbsolutePath().toString();
    private static final String actualImageDir = Paths.get(repositoryPath, "src", "screenshots", "actual").toString();
    private static final String baselineDir = Paths.get(repositoryPath, "src", "screenshots", "baseline").toString();
    private static final String resultDir = Paths.get(repositoryPath, "src", "screenshots", "result").toString();

    public static Boolean checkElementScreenshotIsCorrect(WebDriver driver, WebElement element, String folderName, String imageName) throws Exception {
        String baselineFolderPath = Paths.get(baselineDir, folderName.toLowerCase()).toString();
        File baselineImageFile = Paths.get(baselineFolderPath, imageName.toLowerCase()).toFile();
        File actualImageFile = Paths.get(actualImageDir, "actualImage.png").toFile();
        if (!baselineImageFile.exists()){
            new File(baselineFolderPath).mkdirs();
            takeElementScreenshot(driver, element, baselineImageFile);
            throw new NoSuchElementException("Baseline screenshot did not exist, image created and test set as FAILED");
        }
        takeElementScreenshot(driver, element, actualImageFile);
        boolean isEqual = !compareImageFiles(baselineImageFile, actualImageFile);
        return isEqual;
    }

    public static Boolean checkSrcImageElementIsCorrect(WebDriver driver, WebElement element, String folderName, String imageName) throws Exception {
        String baselineFolderPath = Paths.get(baselineDir, folderName.toLowerCase()).toString();
        File baselineFile = new File(baselineFolderPath, imageName);
        String srcAttributeValue = element.getAttribute("src");
        if (!baselineFile.exists()) {
            try (FileOutputStream fos = new FileOutputStream(baselineFile)) {
                if (srcAttributeValue != null) {
                    fos.write(srcAttributeValue.getBytes());
                } else {
                    throw new NoSuchElementException("Baseline srcImage attribute did not exist");
                }
            }
            throw new NoSuchElementException("Baseline srcImage file did not exist, srcImage file created and test set as FAILED");
        }
        String baselineContent = Files.readString(Paths.get(baselineFolderPath, imageName));
        boolean isEqual = baselineContent.equals(srcAttributeValue);
        if (!isEqual) compareImageSrcFiles(baselineContent, srcAttributeValue);
        return isEqual;
    }


    public static BufferedImage decodeBase64ToImage(String base64) throws IOException {
        String[] parts = base64.split(",");
        String encodedImage = parts[1].strip();
        byte[] decodedBytes = Base64.decodeBase64(encodedImage);

        return ImageIO.read(new ByteArrayInputStream(decodedBytes));
    }

    public static Boolean compareImageSrcFiles(String expectedimg64String, String actualImg64String) throws Exception {
        BufferedImage expectedImage = decodeBase64ToImage(expectedimg64String);
        BufferedImage actualImage = decodeBase64ToImage(actualImg64String);

        ImageDiff diff = new ImageDiffer().makeDiff(expectedImage, actualImage);
        if(diff.hasDiff()) {
            File diffImageFile = Paths.get(resultDir,  "differences.png").toFile();
            ImageIO.write(diff.getMarkedImage(), "png", diffImageFile);
            Files.write(Paths.get(resultDir,  "actualImageSrc.txt"), actualImg64String.getBytes());
            Files.write(Paths.get(resultDir,  "expectedImageSrc.txt"), expectedimg64String.getBytes());
        }
        return diff.hasDiff();
    }

    public static void checkScreenshot(WebDriver driver, String folderName, String imageName) throws Exception {
        checkElementScreenshotIsCorrect(driver, null, folderName.toLowerCase(), imageName.toLowerCase());
    }

    private static void takeElementScreenshot(WebDriver driver, WebElement element, File screenshotPath) throws IOException {
        AShot ashotInstance = new AShot();
        Screenshot screenshot;
        if (element != null) {
            screenshot = ashotInstance
                    .shootingStrategy(ShootingStrategies
                            .viewportPasting(5000))
                    .coordsProvider(new WebDriverCoordsProvider())
                    .takeScreenshot(driver, element);
        } else {
            screenshot = ashotInstance
                    .takeScreenshot(driver);
        }
        ImageIO.write(screenshot.getImage(), "png", screenshotPath);
    }

    private static void takeScreenshot(WebDriver driver, File screenshotPath) throws IOException {
        takeElementScreenshot(driver, null, screenshotPath);
    }

    public static Boolean compareImageFiles(File expectedImage, File actualImage) throws Exception {
        Screenshot expectedScreenshot = new Screenshot(ImageIO.read(expectedImage));
        Screenshot actualScreenshot = new Screenshot(ImageIO.read(actualImage));
        ImageDiff diff = new ImageDiffer().makeDiff(expectedScreenshot, actualScreenshot);
        if(diff.hasDiff()) {
            File diffImageFile = Paths.get(resultDir,  "differences.png").toFile();
            ImageIO.write(diff.getMarkedImage(), "png", diffImageFile);
        }
        return diff.hasDiff();
    }

    public static void ashotConfig() {
        TestDataHelper.createDirectory(resultDir);
        TestDataHelper.createDirectory(baselineDir);
        TestDataHelper.createDirectory(actualImageDir);
    }

    public static void deleteResults() throws IOException {
        FileUtils.cleanDirectory(new File(resultDir));
        FileUtils.cleanDirectory(new File(actualImageDir));
    }
}
