package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class SignUpForm {
    WebDriver driver;
    public SignUpForm (WebDriver driver)
    {
        this.driver = driver;
    }

    //****************locators********
    By gender_radioBtn = By.id("id_gender1");
    By password_input = By.id("password");
    By days_dd = By.id("days");
    By months_dd = By.id("months");
    By years_dd = By.id("years");
    By first_name_input = By.id("first_name");
    By last_name_input = By.id("last_name");
    By company_input = By.id("company");
    By address1_input = By.id("address1");
    By address2_input = By.id("address2");
    By country_dd = By.id("country");
    By state_input = By.id("state");
    By city_input = By.id("city");
    By zipcode_input = By.id("zipcode");
    By mobile_number_input = By.id("mobile_number");
    By submit_button = By.xpath("//button[@data-qa=\"create-account\"]");

    By signupForm =By.xpath("//div[@class=\"login-form\"]/h2[1]");
    //*************actions*************
    public void chooseGender()
    {
        driver.findElement(gender_radioBtn).click();
    }
    public void enterPassword(String Password)
    {
    driver.findElement(password_input).sendKeys(Password);
    }
    public void chooseDate (String Day,String Month , String Year)
    {
        Select select = new Select (driver.findElement(days_dd));
        select.selectByValue(Day);
        select = new Select (driver.findElement(months_dd));
        select.selectByValue(Month);
        select = new Select (driver.findElement(years_dd));
        select.selectByValue(Year);
    }

    public void enterUserData(String pass , String fName , String lName, String company,String address1, String address2, String country , String state, String city,String zipcode, String mobile_number )
    {
        enterPassword(pass);
        enterFirstName(fName);
        enterLastName(lName);
        enterCompany(company);
        enterAddress1(address1);
        enterAddress2(address2);
        country(country);
        enterState(state);
        enterCity(city);
        enterZipcode(zipcode);
        enterNumber(mobile_number);
    }


    public void enterFirstName(String firstname)

    {
        driver.findElement(first_name_input).sendKeys(firstname);
    }
    public void enterLastName(String lastname)

    {
        driver.findElement(last_name_input).sendKeys(lastname);
    }
    public void enterCompany(String company)

    {
        driver.findElement(company_input).sendKeys(company);
    }
    public void enterAddress1(String address1)

    {
        driver.findElement(address1_input).sendKeys(address1);
    }
    public void enterAddress2(String address2)

    {
        driver.findElement(address2_input).sendKeys(address2);
    }
    public void country(String country)
    {
        Select select = new Select(driver.findElement(country_dd));
        select.selectByValue(country);
    }
    public void enterState(String state)

    {
        driver.findElement(state_input).sendKeys(state);
    }
    public void enterCity(String city)

    {
        driver.findElement(city_input).sendKeys(city);
    }
    public void enterZipcode(String zipcode)

    {
        driver.findElement(zipcode_input).sendKeys(zipcode);
    }
    public void enterNumber(String number)

    {
        driver.findElement(mobile_number_input).sendKeys(number);
    }
    public void createAccount()

    {
        driver.findElement(submit_button).click();
    }


    //**************assertions********
    public void navigatedToSignUpForm()
    {
        Assert.assertTrue(driver.findElement(signupForm).isDisplayed());
        Assert.assertTrue(driver.findElement(signupForm).getText().contains("Enter Account Information\n"));
    }
}
