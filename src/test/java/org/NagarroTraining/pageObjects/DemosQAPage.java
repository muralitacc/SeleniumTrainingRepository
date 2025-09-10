package org.NagarroTraining.pageObjects;

import org.NagarroTraining.AbstractComponents.AbstractComponent;
import org.NagarroTraining.utils.CommonMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class DemosQAPage extends AbstractComponent {
    WebDriver driver;
    CommonMethods cm = new CommonMethods();

    public DemosQAPage(WebDriver driver) {
        super(driver);
        //initialization

        this.driver = driver;
        PageFactory.initElements(this.driver, this);
    }


    By frame1 = By.id("frame1");
    By textElement = By.xpath("//h1[text()='This is a sample page']");
    By dragable = By.xpath("//div[@id='draggable']");
    By dropable = By.xpath("//div[@id='droppable']");
    By uploadFile = By.xpath("//input[@id='uploadFile']");
    By uploadFilepath = By.xpath("//p[@id='uploadedFilePath']");
    By downloadFile = By.xpath("//div[@id='uploadFile' and @type='file']");
    By window = By.xpath("//button[@id='windowButton']");


    public void launchDemosQAWebsite(String url) {
        driver.get(url);
    }

    public void switchToFrameAndGetText() {
        launchDemosQAWebsite("https://demoqa.com/frames");
        driver.switchTo().frame(driver.findElement(frame1));
        System.out.println(driver.findElement(textElement).getText());
        driver.switchTo().defaultContent();
    }

    public void dragAndDrop() {
        launchDemosQAWebsite("https://demoqa.com/droppable");
        Actions actions = new Actions(driver);
        actions.dragAndDrop(driver.findElement(dragable), driver.findElement(dropable)).build().perform();
        driver.findElement(dropable).findElement(By.xpath("//p[text()='Dropped!']")).isDisplayed();
    }

    public void setUploadFile() {
        launchDemosQAWebsite("https://demoqa.com/upload-download");
        driver.findElement(uploadFile).sendKeys(System.getProperty("user.dir") + "//src//test//java//org//NagarroTraining//resources//uploadfile.txt");
        //driver.findElement(uploadFilepath).isDisplayed();
        cm.waitForElementVisible(driver, uploadFilepath, 10);
    }


    public void swtichWindows() {
        launchDemosQAWebsite("https://demoqa.com/browser-windows");

        String Windowmsg = "This is a sample page";
        cm.scrollToElement(driver, driver.findElement(window));
        driver.findElement(window).click();
        String parentWindow = driver.getWindowHandle();
        System.out.println(parentWindow);
        for (String childWindow : driver.getWindowHandles()) {
            System.out.println(childWindow);
            if (!childWindow.equals(parentWindow)) {
                driver.switchTo().window(childWindow);
                cm.waitForElementVisible(driver, By.xpath("//h1[@id='sampleHeading']"), 10);
                String text = driver.findElement(By.xpath("//h1[@id='sampleHeading']")).getText();
                Assert.assertEquals(text, Windowmsg);
                driver.close();
            }
        }
        driver.switchTo().window(parentWindow);

    }
}
