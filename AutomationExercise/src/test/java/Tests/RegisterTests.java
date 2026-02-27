package Tests;

import Pages.HomePage;
import Pages.SignUp;
import Pages.SignUpForm;
import org.testng.annotations.Test;


public class RegisterTests extends TestBase {
    HomePage homePage;
    SignUp SignUp;
    SignUpForm SignupForm;



    @Test
    public void validateUserCanRegisterANewAccount()
    {
        homePage = new HomePage(driver);
        SignUp = new  SignUp (driver);
        SignupForm = new SignUpForm(driver);
        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        SignUp.signUpNewUser("ibrahim");
        SignupForm.chooseGender();
        SignupForm.chooseDate("22","1","2002");
        SignupForm.enterUserData("124345","ibrahim","rashid","vois","cairo","mansoura","India","delhi",",rfp","235","12345");
        SignupForm.createAccount();
        SignUp.validateNewUserCreated();
    }
    @Test
    public void validateUserCantRegisterANewAccount ()
    {
        SignUp = new SignUp(driver);
        homePage = new HomePage(driver);
        SignUp = new  SignUp (driver);
        SignupForm = new SignUpForm(driver);
        homePage.navigateToHomePage();
        homePage.clickOnSignUp();
        SignUp.signUpExistedWithUser("sadf","hemara8794sg06@gmail.com");
        SignUp.validateUserCantUseExistingEmail();
    }



}
