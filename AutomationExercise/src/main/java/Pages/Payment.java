package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Payment {
    WebDriver driver;

    public Payment(WebDriver driver) {
        this.driver = driver;

    }
    //*******Locators**********
    By cardName_input = By.xpath("//input[@data-qa=\"name-on-card\"]");
    By cardNUmber_input = By.xpath("//input[@data-qa=\"card-number\"]");
    By cvc_Input = By.xpath("//input[@data-qa=\"cvc\"]");
    By expirMonth_Input = By.xpath("//input[@data-qa=\"expiry-month\"]");
    By expirYear_Input = By.xpath("//input[@data-qa=\"expiry-year\"]");
    By pay_BT = By.id("submit");
    By orderPlaced_Text = By.xpath("//h2[@data-qa=\"order-placed\"]");

    //*******Actions********
   public void addCardDetails(String cardName, String cardNumber,String cvc , String expirMonth , String expirYear )
   {
    driver.findElement(cardName_input).sendKeys(cardName);
    driver.findElement(cardNUmber_input).sendKeys(cardNumber);
    driver.findElement(cvc_Input).sendKeys(cvc);
    driver.findElement(expirMonth_Input).sendKeys(expirMonth);
    driver.findElement(expirYear_Input).sendKeys(expirYear);
    driver.findElement(pay_BT).click();
   }

    //********Assertions*******
    public void validateThatOrderWasPlacedSuccessfully()
    {
        Assert.assertTrue(driver.findElement(orderPlaced_Text).isDisplayed());
        Assert.assertEquals(driver.findElement(orderPlaced_Text).getText(),"ORDER PLACED!");
    }
}
