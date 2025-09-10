package org.NagarroTraining.tests;

import org.NagarroTraining.AbstractComponents.AbstractComponent;
import org.NagarroTraining.pageObjects.Homepage;
import org.NagarroTraining.utils.Base;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import java.io.IOException;

public class SampleTest extends Base {

    WebDriver driver;


    public SampleTest() throws IOException {
    }

    @Test
    public void launchAmazon() throws IOException {
        openBrowser();
        homepage.launchAmazonWebsite();
    }
    @Test
    public void getTodaysDealProductList() throws IOException, InterruptedException {
        openBrowser();
        //homepage.launchAmazonWebsite();
        homepage.getListOfTodaysDeals();
    }
    @Test
    public void searchProductandGetResults() throws IOException, InterruptedException {
        openBrowser();
        //homepage.launchAmazonWebsite();
        homepage.searchandgetresults();
    }

    @Test
    public void switchFramesTest() throws IOException, InterruptedException {
        openBrowser();
        demosQAPage.switchToFrameAndGetText();
    }
    @Test
    public void dragDrop() throws IOException, InterruptedException {
        openBrowser();
        demosQAPage.dragAndDrop();
    }
    @Test
    public void uploadFunction() throws IOException, InterruptedException {
        openBrowser();
        demosQAPage.setUploadFile();

    }
    @Test
    public void swtichToWindowandGetText() throws IOException, InterruptedException {
        openBrowser();
        demosQAPage.swtichWindows();

    }

}
