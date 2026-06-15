package Tests;

import Utilities.ScreenShot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v138.network.Network;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

public class TestBase {

    public EdgeDriver driver ;

    @BeforeClass
    public void preconditions()
    {
        EdgeOptions options = new EdgeOptions();
        driver = new EdgeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        DevTools devTools = driver.getDevTools();
//        devTools.createSession();
//
//        devTools.send(Network.enable(
//                Optional.empty(),
//                Optional.empty(),
//                Optional.empty(),
//                Optional.empty()
//        ));
//        devTools.send(Network.setBlockedURLs(List.of(
//                "*doubleclick.net*",
//                "*googlesyndication.com*",
//                "*adservice.google.com*",
//                "*googletagmanager.com*"
//        )));
    }

    @AfterClass
    public void tearDown()
    {
        driver.quit();
    }

    @AfterMethod
    public void checkMethod(ITestResult result)
    {
        if(result.getStatus() == ITestResult.FAILURE)
        {
            ScreenShot.takeScreenshot(driver);
        }
    }


}
