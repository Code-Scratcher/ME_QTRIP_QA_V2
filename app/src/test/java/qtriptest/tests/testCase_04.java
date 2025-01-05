package qtriptest.tests;

import net.bytebuddy.agent.builder.AgentBuilder.Default;
import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.ReportSingleton;
import qtriptest.pages.AdventureDetailsPage;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HistoryPage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.naming.directory.SearchResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class testCase_04 {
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

	@Test(description = "Booking history flow", groups = {"Reliability Flow"}, dataProvider = "data-provider", dataProviderClass = DP.class, enabled = true, priority = 4)
    public static void TestCase04(String userName, String password, String dataSet1, String dataSet2, String dataSet3) throws InterruptedException
	{
		ExtentTest test = report.createTest("TestCase04-Qtrip","For testing Booking history flow");
		AdventurePage adventurePage = new AdventurePage(driver);
		HistoryPage historyPage = new HistoryPage(driver);
		AdventureDetailsPage adventureDetailsPage = new AdventureDetailsPage(driver);
		
		SoftAssert sa = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();

		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.registerUser(userName, password, true);
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/pages/login"));
		sa.assertTrue(driver.getCurrentUrl().equals("https://qtripdynamic-qa-frontend.vercel.app/pages/login"), "NOT redirected to login page");

		Thread.sleep(1000);
		LoginPage loginPage = new LoginPage(driver);
		loginPage.performLogin(registerPage.lastGeneratedUsername, password);
		wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/"));
		sa.assertTrue(homePage.isUserLogedIn(), "user not loged in");

		for(int i = 0; i<=2 ; i++){
			String[] data = null;
			// implement switch cae or if else of other data sets
			switch (i) {
				case 0:
					data = dataSet1.split(";");
					break;

				case 1:
					data = dataSet2.split(";");
					break;

				case 2:
					data = dataSet3.split(";");
					break;

				default:
					break;
			}
			String cityName = null;
			String adventureName = null;
			String guestName = null;
			String date = null;
			String count = null;
			if(data.length == 5) {
				cityName = data[0];
				adventureName = data[1];
				guestName = data[2];
				date = data[3];
				count = data[4];
			}

			Thread.sleep(1000);
			homePage.searchCity(cityName);
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(homePage.searchResultElement));
			Thread.sleep(1000);
			Assert.assertEquals(homePage.searchResultElement.getText(), cityName, "Other city found");

			homePage.selectCity();
			wait.until(ExpectedConditions.and(
				ExpectedConditions.urlContains("/pages/adventures/"),
				ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements)));


			Thread.sleep(1000);
			adventurePage.selectAdventure(adventureName);
			wait.until(ExpectedConditions.urlContains("/adventures/detail/?adventure"));

			Thread.sleep(1000);
			adventureDetailsPage.bookAdventure(guestName, date, Integer.parseInt(count));
			wait.until(ExpectedConditions.or(
				ExpectedConditions.alertIsPresent(),
				ExpectedConditions.presenceOfElementLocated(By.id("reserved-banner"))));

			
			Thread.sleep(1000);
			Assert.assertTrue(adventureDetailsPage.isBoookingSuccessful(), "Booking not successful");
			
			homePage.navigateToHomePage();

		}

		adventureDetailsPage.clickReservations();
		wait.until(ExpectedConditions.and(
			ExpectedConditions.urlContains("/reservations/"),
			ExpectedConditions.visibilityOfAllElements(historyPage.reservationDetailsElements)));

		Thread.sleep(1000);

		sa.assertTrue(historyPage.reservationDetailsElements.size()==3, "more than 3 or less than 3 booking are present");
		if(historyPage.reservationDetailsElements.size()==3){
			test.log(Status.PASS, "Reservation is cancelled");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"reservation is not cancelled even after cancel click");
		}
	
		sa.assertAll();
    }


    @AfterClass(alwaysRun = true, enabled = true)
	public void closeDriver() {
		report.flush();
		System.out.println("Quit Driver");
			driver.close();
            driver.quit();
    }
}
