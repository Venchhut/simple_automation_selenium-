package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Main {
    public static void main(String[] args) {

        // Start Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        try {
            driver.get("https://www.youtube.com");

            dismissConsentIfPresent(driver);

            // Locate the search box, type query, submit
            WebElement searchBox = wait.until(
                    ExpectedConditions.elementToBeClickable(By.name("search_query"))
            );
            searchBox.sendKeys("Java automation testing with Selenium");
            searchBox.sendKeys(Keys.RETURN);

            WebElement firstVideo = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//ytd-video-renderer//a[@id='video-title'])[1]")
                    )
            );

            firstVideo.click();

            // Wait until the video page loads (title change)
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("watch"),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("ytd-watch-flexy, #movie_player"))
            ));

            // Print final page title
            System.out.println("Playing video: " + driver.getTitle());

        } finally {

        }
    }

    private static void dismissConsentIfPresent(WebDriver driver) {
        try {
            driver.findElement(By.xpath("//button[.//span[contains(text(),'Accept')]]")).click();
        } catch (Exception ignored) {}
        try {
            driver.findElement(By.xpath("//button[.//span[contains(text(),'I agree')]]")).click();
        } catch (Exception ignored) {}
    }
}
