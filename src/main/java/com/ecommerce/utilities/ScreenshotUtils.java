package com.ecommerce.utilities;

import java.io.File;
import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver, String testName) {

       try {

   // Create screenshot folder
            Path screenshotDir = Paths.get("screenshots");
            Files.createDirectories(screenshotDir);

// Generate timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

// Generate screenshot name
            String fileName = testName + "_" + timestamp + ".png";

            Path destination = screenshotDir.resolve(fileName);

  // Capture screenshot
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

  // Copy screenshot to destination
            Files.copy(source.toPath(), destination);
            System.out.println("Screenshot saved: " + destination.toAbsolutePath());
         return destination.toAbsolutePath().toString();

        } catch (IOException e) {

            throw new RuntimeException(
                "Unable to capture screenshot", e);
        }
    }
}
