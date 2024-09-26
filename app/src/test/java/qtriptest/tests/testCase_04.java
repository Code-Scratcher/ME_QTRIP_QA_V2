package qtriptest.tests;

import net.bytebuddy.agent.builder.AgentBuilder.Default;
import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.AdventureDetailsPage;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HistoryPage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;
import java.net.MalformedURLException;
import java.net.URL;
import javax.naming.directory.SearchResult;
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

	// Method to help us log our Unit Tests
	public static void logStatus(String type, String message, String status) {
		System.out.println(String.format("%s |  %s  |  %s | %s",
				String.valueOf(java.time.LocalDateTime.now()), type, message, status));
	}

	// Iinitialize webdriver for our Unit Tests
	@BeforeClass(enabled = true, alwaysRun = true)
	public static void createDriver() throws MalformedURLException {
        logStatus("driver", "Initializing driver", "Started");
		driver = DriverSingleton.getDriver();
    }

	@Test(description = "For testing booking and cancellation", dataProvider = "data-provider", dataProviderClass = DP.class, enabled = true, priority = 3)
    public static void testCase04(String userName, String password, String dataSet1, String dataSet2, String dataSet3) throws InterruptedException
	{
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
			//homePage.navigateToHomePage();
			homePage.searchCity(cityName);
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(homePage.searchResultElement));
			Thread.sleep(1000);
			Assert.assertEquals(homePage.searchResultElement.getText(), cityName, "Other city found");
			homePage.searchResultElement.click();
			wait.until(ExpectedConditions.urlContains("/pages/adventures/"));

			Thread.sleep(1000);
			AdventurePage adventurePage = new AdventurePage(driver);
			adventurePage.selectAdventure(adventureName);
			wait.until(ExpectedConditions.urlContains("/adventures/detail/?adventure"));

			Thread.sleep(1000);
			AdventureDetailsPage adventureDetailsPage = new AdventureDetailsPage(driver);
			adventureDetailsPage.bookAdventure(guestName, date, Integer.parseInt(count));
			wait.until(ExpectedConditions.or(
			ExpectedConditions.alertIsPresent()
			,ExpectedConditions.presenceOfElementLocated(By.id("reserved-banner"))));

			
			Thread.sleep(1000);
			Assert.assertTrue(adventureDetailsPage.isBoookingSuccessful(), "Booking not successful");

		}


		// Thread.sleep(1000);
		// homePage.searchCity(searchCity);
		// Thread.sleep(3000);
		// wait.until(ExpectedConditions.visibilityOf(homePage.searchResultElement));
		// Thread.sleep(1000);
		// Assert.assertEquals(homePage.searchResultElement.getText(), searchCity, "Other city found");
		// homePage.searchResultElement.click();
		// wait.until(ExpectedConditions.urlContains("/pages/adventures/"));

		// Thread.sleep(1000);
		// AdventurePage adventurePage = new AdventurePage(driver);
		// adventurePage.selectAdventure(adventureName);
		// wait.until(ExpectedConditions.urlContains("/adventures/detail/?adventure"));

		// Thread.sleep(1000);
		// AdventureDetailsPage adventureDetailsPage = new AdventureDetailsPage(driver);
		// adventureDetailsPage.bookAdventure(guestName, date, Integer.parseInt(count));
		// wait.until(ExpectedConditions.or(
		// 	ExpectedConditions.alertIsPresent()
		// 	,ExpectedConditions.presenceOfElementLocated(By.id("reserved-banner"))));

			
		// Thread.sleep(1000);
		// Assert.assertTrue(adventureDetailsPage.isBoookingSuccessful(), "Booking not successful");

		// adventureDetailsPage.clickReservations();
		// wait.until(ExpectedConditions.urlContains("/reservations/"));

		// Thread.sleep(1000);
		// HistoryPage historyPage = new HistoryPage(driver);
		// String transactionID = historyPage.getReservations(guestName);

		// historyPage.cancelReservation(transactionID);
		// wait.until(ExpectedConditions.invisibilityOfElementWithText(
		// 	By.xpath("//th[@scope='row']"), transactionID));

		// Thread.sleep(1000);
		// driver.get(driver.getCurrentUrl()); // page refreshed

		// sa.assertTrue(historyPage.reservationDetailsElements.isEmpty(), "reservation is not cancelled even after cancel click");	
		sa.assertAll();
    }


    @AfterClass(alwaysRun = true, enabled = true)
	public void closeDriver() {
		System.out.println("Quit Driver");
			driver.close();
            driver.quit();
    }
}
