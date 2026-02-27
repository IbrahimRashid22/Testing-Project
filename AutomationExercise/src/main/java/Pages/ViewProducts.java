package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ViewProducts {
    WebDriver driver;

    public ViewProducts(WebDriver driver) {
        this.driver = driver;
    }
    //********Locators*********
    By quantity_BT = By.id("quantity");
    By addToCart_BT = By.xpath("//button[@class=\"btn btn-default cart\"]");
    By viewCart_BT = By.xpath("//*[@id=\"cartModal\"]/div/div/div[2]/p[2]/a");
    By name_input = By.id("name");
    By email_input = By.id("email");
    By review_input = By.id("review");
    By addReview = By.id("button-review");


    //********Actions********
    public void sendQuantity(String quantity)
    {
        driver.findElement(quantity_BT).clear();
        driver.findElement(quantity_BT).sendKeys(quantity);
        driver.findElement(addToCart_BT).click();
        driver.findElement(viewCart_BT).click();
    }
    public void addReview(String name,String email, String review)
    {
     driver.findElement(name_input).sendKeys(name);
     driver.findElement(email_input).sendKeys(email);
     driver.findElement(review_input).sendKeys(review);
     driver.findElement(addReview).click();
    }

    //*******Assertions********
}
