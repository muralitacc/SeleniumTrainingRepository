package org.NagarroTraining.pageObjects;

import org.NagarroTraining.AbstractComponents.AbstractComponent;
import org.NagarroTraining.utils.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class LoginPage extends AbstractComponent {
    WebDriver driver;
    public LoginPage(WebDriver driver) {
        super(driver);
        //initialization

        this.driver= driver;
        PageFactory.initElements(this.driver, this);
    }


   @FindBy(id="username")
    WebElement username;


}
