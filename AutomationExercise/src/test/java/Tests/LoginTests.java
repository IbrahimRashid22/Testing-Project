package Tests;

import Pages.HomePage;
import Pages.SignUp;

import org.testng.annotations.Test;


public class LoginTests extends TestBase{

    HomePage homePage;
    SignUp signUp;

    @Test
    public void validateUserCanSignIn() {
        homePage = new HomePage(driver);
        signUp = new SignUp(driver);

        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        signUp.loginUser("hemara879406@gmail.com", "12345");
        signUp.validateUserLogedIN();
    }
    @Test
    public void validateUserCantSignInWithInvalidData() {
        homePage = new HomePage(driver);
        signUp = new SignUp(driver);

        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        signUp.loginUser("hemara8794sg06@gmail.com", "1234sg5");
        signUp.validateUnsuccessfulLogin();
    }
}
