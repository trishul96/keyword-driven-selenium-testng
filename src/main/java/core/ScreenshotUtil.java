package core;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String stepName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String ts = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());

            String safe = stepName.replaceAll("[^a-zA-Z0-9_\\.]", "_");

            String dir = System.getProperty("user.dir")
                    + "/reports/screenshots/";

            Files.createDirectories(Paths.get(dir));

            String path = dir + safe + "_" + ts + ".png";

            Files.copy(src.toPath(), Paths.get(path), StandardCopyOption.REPLACE_EXISTING);

            return path;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
 