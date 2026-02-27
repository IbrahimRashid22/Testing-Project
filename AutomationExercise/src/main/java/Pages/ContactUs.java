package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ContactUs {
    WebDriver driver;

    public ContactUs(WebDriver driver) {
        this.driver = driver;

    }
    //**********Locators************
    By contactUs = By.xpath("//div[@class=\"col-sm-12\"]");


    //********Actions*******


    //******Assertions*********
    public void validateUserNavigatedToContactUsPage()
    {
        Assert.assertTrue(driver.findElement(contactUs).isDisplayed());
        Assert.assertEquals(driver.findElement(contactUs).getText(),"CONTACT US");
    }
}
