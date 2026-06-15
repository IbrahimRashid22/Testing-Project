package Utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementActions {

    private static WebDriverWait wait ;

    public static void click(WebDriver driver , By elementLocator)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        wait.until(ExpectedConditions.elementToBeClickable(elementLocator));
        driver.findElement(elementLocator).click();
    }

    public static void type(WebDriver driver , By elementLocator , String text)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        driver.findElement(elementLocator).sendKeys(text);
    }

    public static void hover(WebDriver driver , By elementLocator)
    {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(elementLocator));
    }
}
