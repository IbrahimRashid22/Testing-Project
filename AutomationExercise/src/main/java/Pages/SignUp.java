package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class SignUp {
    WebDriver driver;
    String email ;
    public SignUp (WebDriver driver)
    {
        this.driver = driver;
    }
    //********locators*******
    By signUpName = By.xpath("//form[@action=\"/signup\"]/input[2]");
    By signUpEmail = By.xpath("//form[@action=\"/signup\"]/input[3]");
    By clickButton = By.xpath("//button[@data-qa=\"signup-button\"]");
    By signupForm =By.xpath("//div[@class=\"login-form\"]/h2[1]");
    By signUP_msg = By.className("signup-form");
    By logIN_email = By.xpath("//input[@data-qa=\"login-email\"]");
    By logIn_pass = By.xpath("//input[@data-qa=\"login-password\"]");
    By logIn_buttin = By.xpath("//button[@data-qa=\"login-button\"]");
    By logout_button = By.xpath("//ul[@class=\"nav navbar-nav\"]/li[4]");
    By incorrectText = By.xpath("//form[@action=\"/login\"]/p");
    By existUserText = By.xpath("//form[@action=\"/signup\"]/p");
    //***********actions*******
    public void signUpNewUser(String name)
    {
        int random ;
        random = (int) (Math.random()*1000000);

        driver.findElement(signUpName).sendKeys(name);
        driver.findElement(signUpEmail).sendKeys("hemara"+random+"@gmail.com");
        driver.findElement(clickButton).click();
    }
    public void loginUser (String email, String password )
    {
        driver.findElement(logIN_email).sendKeys(email);
        driver.findElement(logIn_pass).sendKeys(password);
        driver.findElement(logIn_buttin).click();

    }
    public void signUpExistedWithUser (String name , String existed_user )
    {
        driver.findElement(signUpName).sendKeys(name);
        driver.findElement(signUpEmail).sendKeys(existed_user);
        driver.findElement(clickButton).click();
    }

    //********assertions*********
    public void validateSignUpPage()
    {
        Assert.assertTrue(driver.findElement(signUP_msg).isDisplayed());
        Assert.assertTrue(driver.findElement(signUP_msg).getText().contains("New User Signup!"));
    }
    public void navigatedToSignUpForm()
    {
        Assert.assertTrue(driver.findElement(signupForm).isDisplayed());
        Assert.assertTrue(driver.findElement(signupForm).getText().contains("Enter Account Information\n"));
    }
    public void validateNewUserCreated()
    {
        Assert.assertTrue(driver.findElement(By.xpath("//h2[@data-qa=\"account-created\"]")).isDisplayed());
        Assert.assertEquals(driver.findElement(By.xpath("//h2[@data-qa=\"account-created\"]")).getText(), "ACCOUNT CREATED!");
    }
    public void validateUserLogedIN()
    {
        Assert.assertTrue(driver.findElement(logout_button).isDisplayed());
        Assert.assertEquals(driver.findElement(logout_button).getText(),"Logout");
    }
    public void validateUnsuccessfulLogin()
    {
        Assert.assertTrue(driver.findElement(incorrectText).isDisplayed());
        Assert.assertEquals(driver.findElement(incorrectText).getText(),"Your email or password is incorrect!");
    }
    public void validateUserCantUseExistingEmail()
    {
        Assert.assertTrue(driver.findElement(existUserText).isDisplayed());
        Assert.assertEquals(driver.findElement(existUserText).getText(),"Email Address already exist!");
    }
}
