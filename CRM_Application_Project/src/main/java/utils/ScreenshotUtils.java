package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import factory.DriverFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    public static String takeScreenshot(String namePrefix) {
        try {
            TakesScreenshot ts = (TakesScreenshot) factory.DriverFactory.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String destDir = "target/screenshots";
            Files.createDirectories(Paths.get(destDir));
            String destPath = destDir + "/" + namePrefix + "_" + timestamp + ".png";
            Path dest = Paths.get(destPath);
            Files.copy(src.toPath(), dest);
            return destPath;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
