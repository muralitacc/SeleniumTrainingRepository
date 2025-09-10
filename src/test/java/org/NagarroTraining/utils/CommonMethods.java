package org.NagarroTraining.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class CommonMethods {

    public String getPropertyValue(String key) throws IOException {
        //code to read value from config.properties file
        Properties prop = new Properties();

        // Load file from absolute or relative path
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/org/NagarroTraining/resources/data.properties");
        prop.load(fis);

        // Access values
        return prop.getProperty(key);
    }

    public void setPropertyValue(String key, String value) throws IOException {
        //code to read value from config.properties file
        Properties prop = new Properties();

        // Load file from absolute or relative path
        FileInputStream fis = new FileInputStream(System.getProperty("user.home") + "//src//test//java//org//NagarroTraining//resources//data.properties");
        prop.load(fis);

        // Access values
        prop.setProperty(key, value);
    }
    public WebElement waitForElementVisible(WebDriver driver, By locator, int timeoutInSeconds) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public void scrollToElement(WebDriver driver,WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    public void scrollToBottom(WebDriver driver) {
        WebElement html = driver.findElement(By.tagName("html"));
        html.sendKeys(Keys.END);
    }
    public void scrollToCoordinates(WebDriver driver,int x,int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(arguments[0], arguments[1]);", x, y);


    }
}
