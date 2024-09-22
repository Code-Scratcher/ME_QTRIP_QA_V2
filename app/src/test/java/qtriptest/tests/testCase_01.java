package qtriptest.tests;

import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

public class testCase_01 {
    static RemoteWebDriver driver;

	// Method to help us log our Unit Tests
	public static void logStatus(String type, String message, String status) {
		System.out.println(String.format("%s |  %s  |  %s | %s",
				String.valueOf(java.time.LocalDateTime.now()), type, message, status));
	}

	// Iinitialize webdriver for our Unit Tests
	@BeforeClass(enabled = true, alwaysRun = true)
	public RemoteWebDriver createDriver() throws MalformedURLException {
        logStatus("driver", "Initializing driver", "Started");
		final DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(BrowserType.CHROME);
		driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);
		driver.manage().window().maximize();
        return driver;
    }


    @Test(description = "For testing user login", enabled = true)
    public static void testCase() throws InterruptedException{
		SoftAssert sa = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();
		homePage.cickRegister();
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/pages/register/"));
		sa.assertTrue(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/register/"), "NOT redirected to register page");

		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.registerUser("username@123", "password", true);
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/pages/login"));
		sa.assertTrue(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/login"), "NOT redirected to login page");

		LoginPage loginPage = new LoginPage(driver);
		loginPage.performLogin(registerPage.lastGeneratedUsername, "password");
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/"));
		sa.assertTrue(homePage.isUserLogedIn(), "user not loged in");

		homePage.clickLogout();	
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@id='navbarNavDropdown']//div[contains(text(),'Logout')]")));
		sa.assertFalse(homePage.isUserLogedIn(), "User is still loged in");
    }

    @AfterClass(alwaysRun = true, enabled = true)
	public void closeDriver() {
        if(driver!=null){
            driver.close();
            driver.quit();
        }
    }

}
