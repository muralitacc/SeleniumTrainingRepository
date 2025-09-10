package org.NagarroTraining.utils;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.NagarroTraining.pageObjects.DemosQAPage;
import org.NagarroTraining.pageObjects.Homepage;
import org.NagarroTraining.pageObjects.LoginPage;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;

import java.io.File;
import java.io.IOException;

import java.time.Duration;

public class Base {

    static CommonMethods cm = new CommonMethods();

    public WebDriver driver;

public Homepage homepage;
   public LoginPage loginPage;
    public DemosQAPage demosQAPage;

    public Base() throws IOException {
    }

    public WebDriver initializeDriver() throws IOException

    {

        String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") :cm.getPropertyValue("browser");
        //prop.getProperty("browser");

        if (browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            if(browserName.contains("headless")){
                options.addArguments("headless");
            }
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();//full screen

        } else if (browserName.equalsIgnoreCase("firefox")) {
//            System.setProperty("webdriver.gecko.driver",
//                    "geckodriver.exe");
            driver = new FirefoxDriver();
            // Firefox
        } else if (browserName.equalsIgnoreCase("edge")) {
            // Edge
            //System.setProperty("webdriver.edge.driver", "edge.exe");
            driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;

    }


    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
    {
        TakesScreenshot ts = (TakesScreenshot)driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
        FileUtils.copyFile(source, file);
        return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";


    }
    public void openBrowser() {
        try {
           driver= initializeDriver();
            homepage = new Homepage(driver);
            loginPage = new LoginPage(driver);
            demosQAPage=new DemosQAPage(driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void switchToFrameAndGetText()
    {
        demosQAPage.switchToFrameAndGetText();
    }

        @AfterMethod(alwaysRun=true)
        public void tearDown() {
            driver.close();
        }

}
