package Utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenShot {

    public static void takeScreenshot(WebDriver driver) {
        try {
            // Create screenshots folder if it doesn't exist
            File folder = new File("screenshots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Generate unique file name
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String fileName = "Screenshot_" + timestamp + ".png";

            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(
                    screenshot.toPath(),
                    new File(folder, fileName).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: screenshots/" + fileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
