package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.openqa.selenium.interactions.Actions;


public class Cart {
    WebDriver driver;

    public Cart(WebDriver driver) {
        this.driver = driver;
    }
    //*******Locators********
    By cart_Quantity = By.className("cart_quantity");
    By checkout_BT = By.xpath("//a[@class=\"btn btn-default check_out\"]");
    By loginAfterCheckOut = By.xpath("//div[@class=\"modal-body\"]//a");
    By textArea = By.className("form-control");
    By placeOrder = By.xpath("//a[@href=\"/payment\"]");
    By remove_BT = By.xpath("//a[@data-product-id=\"1\"]");
    By emptyCartText = By.xpath("//*[@id=\"empty_cart\"]/p");
    //********Actions********
    public void moveToCheckOut()
    {
        driver.findElement(checkout_BT).click();
    }
    public void proceedToRegister()
    {
        driver.findElement(loginAfterCheckOut).click();
    }
    public void addDescription(String discrip)
    {
        driver.findElement(textArea).sendKeys(discrip);
        driver.findElement(placeOrder).click();
    }
    public void removeFromCart()
    {
        Actions actions = new Actions(driver);
        WebElement blueTopProduct = driver.findElement(remove_BT);
        actions.moveToElement(blueTopProduct).perform();
        driver.findElement(remove_BT).click();
    }
    //********assertions*******
    public void validateTheQuantity(String quantity)
    {
        Assert.assertTrue(driver.findElement(cart_Quantity).isDisplayed());
        Assert.assertEquals(driver.findElement(cart_Quantity).getText(),quantity);
    }
    public void validateTheCartIsEmptyAfterRemoving()
    {
        Assert.assertTrue(driver.findElement(emptyCartText).isDisplayed());
        Assert.assertTrue(driver.findElement(emptyCartText).getText().contains("Cart is empty! Click here to buy products."));
    }
}

