package qtriptest.tests;

import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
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
import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.ReportSingleton;

public class testCase_01 {
    static RemoteWebDriver driver;
	static ExtentReports report;

	// Method to help us log our Unit Tests
	public static void logStatus(String type, String message, String status) {
		System.out.println(String.format("%s |  %s  |  %s | %s",
				String.valueOf(java.time.LocalDateTime.now()), type, message, status));
	}

	// Iinitialize webdriver for our Unit Tests
	@BeforeClass(enabled = true, alwaysRun = true)
	public static void createDriver() throws IOException {
        logStatus("driver", "Initializing driver", "Started");
		driver = DriverSingleton.getDriver();
		report = ReportSingleton.getExtentReport();
    }


    @Test(description = "For testing user login", groups = {"Login Flow"}, dataProvider = "data-provider", dataProviderClass= DP.class, enabled = true, priority = 1)
    public static void TestCase01(String userName, String password) throws InterruptedException{
		ExtentTest test = report.createTest("TestCase01-Qtrip","For testing user login");

		SoftAssert sa = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();
		homePage.cickRegister();
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/pages/register/"));
		sa.assertTrue(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/register/"), "NOT redirected to register page");

		if(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/register/")){
			test.log(Status.PASS, "Redirected to register page");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"Navigation to register page Fail");
		}


		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.registerUser(userName, password, true);
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/pages/login"));
		sa.assertTrue(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/login"), "NOT redirected to login page");

		if(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/login")){
			test.log(Status.PASS, "Redirected to login page");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"Navigation to login page Fail");
		}

		LoginPage loginPage = new LoginPage(driver);
		loginPage.performLogin(registerPage.lastGeneratedUsername, password);
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/"));
		sa.assertTrue(homePage.isUserLogedIn(), "user not loged in");
		if(homePage.isUserLogedIn()){
			test.log(Status.PASS, "User Loged in ");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"User not loged in");
		}

		homePage.clickLogout();	
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@id='navbarNavDropdown']//div[contains(text(),'Logout')]")));
		sa.assertFalse(homePage.isUserLogedIn(), "User is still loged in");
		if(!homePage.isUserLogedIn()){
			test.log(Status.PASS, "User loged out");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"User is still loged in");
		}
		
		sa.assertAll();
    }

    @AfterClass(alwaysRun = true, enabled = false)
	public void closeDriver() {
		report.flush();

		System.out.println("Quit Driver");
		driver.close();
		driver.quit();
    }

}
