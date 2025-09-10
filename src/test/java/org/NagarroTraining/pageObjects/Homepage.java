package org.NagarroTraining.pageObjects;

import org.NagarroTraining.AbstractComponents.AbstractComponent;
import org.NagarroTraining.utils.CommonMethods;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.List;

public class Homepage extends AbstractComponent {
    WebDriver driver;

    public Homepage(WebDriver driver) throws IOException {
        super(driver);
        //initialization

        this.driver = driver;
        PageFactory.initElements(this.driver, this);
    }

    CommonMethods cm = new CommonMethods();


    By amazonLogo = By.xpath("//a[@aria-label='Amazon.in']");
    By continueShoppingButton = By.xpath("//button[text()='Continue shopping']");
    By todaysdeal = By.xpath("//a[@class='nav-a  ']");
    By todaysdealproducts = By.xpath("//span[@class='a-truncate-cut']");
    By viewMoreDealsButton = By.xpath("//button[text()='View more deals']");
    By searchBox = By.xpath("//input[@id='twotabsearchtextbox']");
    By searchList = By.xpath("//div[@role='listitem' and @data-component-type='s-search-result'] //a/h2/span");


    boolean flag = true;

    public void launchAmazonWebsite() throws IOException {

        driver.get(cm.getPropertyValue("app_url"));
        WebElement logo = null;
        try {
            logo = driver.findElement(amazonLogo);
        } catch (NoSuchElementException e) {
            //WebElement logo = driver.findElement(amazonLogo);
            WebElement continueShopping = driver.findElement(continueShoppingButton);
            if (continueShopping.isDisplayed()) {
                continueShopping.click();
            }
            logo = driver.findElement(amazonLogo);
        } finally {
            if (logo.isDisplayed()) {
                System.out.println("Amazon homepage launched successfully");
            } else {
                System.out.println("Failed to launch Amazon homepage");
            }
        }


    }


    public void getListOfTodaysDeals() throws IOException, InterruptedException {

        launchAmazonWebsite();
        cm.waitForElementVisible(driver, todaysdeal, 10);
        for (WebElement el : driver.findElements(todaysdeal)) {
            //System.out.println(el.getText());
            if (el.getText().trim().equalsIgnoreCase("Today's Deals")) {
                el.click();
                System.out.println("Clicked on Today's Deals link");
                break;
            }
        }

        cm.waitForElementVisible(driver, todaysdealproducts, 10);


//        while (flag) {
//            recurringScroll();
//        }

        List<WebElement> allDealsProducts = driver.findElements(todaysdealproducts);
        int count = allDealsProducts.size();
        System.out.println("Total number of products in Today's Deals: " + count);
        allDealsProducts.forEach(x -> {
            try {
                Thread.sleep(3000);
                Point point = x.getLocation();
                point.getX();
                point.getY();
                System.out.println(point.getX() + " " + point.getY());
                cm.scrollToElement(driver, x);
                System.out.println(x.getText());

            } catch (Exception e) {
            }

        });

    }

    //
//    public void recurringScroll() {
//        try {
//            WebElement viewMoreDeals = driver.findElement(viewMoreDealsButton);
//            viewMoreDeals.isDisplayed();
//            cm.scrollToElement(driver,viewMoreDeals);
//            flag=false;
//        } catch (NoSuchElementException e) {
//            cm.scrollToBottom(driver);
//            flag = true;
//        }
//
//    }
    public void searchandgetresults() throws IOException, InterruptedException {

        launchAmazonWebsite();
        WebElement searchb=driver.findElement(searchBox);
        searchb.sendKeys("Samsung mobiles"+ Keys.ENTER);
        List<WebElement> searchResults=driver.findElements(searchList);
        List<String> resultNames=searchResults.stream().map(s->s.getText()).toList();
        System.out.println("Total number of search results: "+resultNames.size());
        resultNames.forEach(s-> System.out.println(s));

    }

}


