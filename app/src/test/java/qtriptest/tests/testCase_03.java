package qtriptest.tests;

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

public class testCase_03 {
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

	@Test(description = "For testing booking and cancellation", enabled = true, priority = 2)
    public static void testCase03() throws InterruptedException
	{
		SoftAssert sa = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();

		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.registerUser("username@123", "password", true);

		Thread.sleep(1000);

		LoginPage loginPage = new LoginPage(driver);
		loginPage.performLogin(registerPage.lastGeneratedUsername, "password");

		Thread.sleep(1000);
		
		homePage.searchCity("Bengaluru");
		Thread.sleep(3000);
		Assert.assertEquals(homePage.searchResultElement.getText(), "Bengaluru", "Other city found");
		homePage.searchResultElement.click();
		wait.until(ExpectedConditions.urlContains("/pages/adventures/"));

		Thread.sleep(3000);

		AdventurePage adventurePage = new AdventurePage(driver);
		adventurePage.selectAdventure("Niaboytown");

		Thread.sleep(3000);

		AdventureDetailsPage adventureDetailsPage = new AdventureDetailsPage(driver);
		adventureDetailsPage.bookAdventure("Silvester Stallone", "10-12-2024", 3);
		wait.until(ExpectedConditions.or(
			ExpectedConditions.alertIsPresent()
			,ExpectedConditions.presenceOfElementLocated(By.id("reserved-banner"))));

			
		Thread.sleep(1000);
		Assert.assertTrue(adventureDetailsPage.isBoookingSuccessful(), "Booking not successful");

		adventureDetailsPage.clickReservations();

		Thread.sleep(3000);
		HistoryPage historyPage = new HistoryPage(driver);
		historyPage.getReservations();

		historyPage.cancelReservation("4b218cfac8235bf7");

		driver.get(driver.getCurrentUrl()); // page refreshed

		


		// Thread.sleep(1000);
		// adventurePage.setFilterByCategory(categoryFilter);
		// wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));
		// Thread.sleep(1000);
		// // for (WebElement adventure : adventurePage.adventuresElements) {
		// // 	WebElement activityTypeElement = adventure.findElement(By.xpath(".//div[@class='category-banner']"));
		// // 	String activityType = activityTypeElement.getText();
		// // 	sa.assertTrue(activityType.equalsIgnoreCase("Beaches"), " Non beach adventure found for beach categoty filter");
		// // }
		// sa.assertTrue(adventurePage.getResultCount()==Integer.parseInt(selectedFilterResult), "more or less no. number of adventure found");
		// System.out.println("With Filter : " + adventurePage.getResultCount());
		// //clearing filters
		// adventurePage.durationClearButton.click();
		// //Thread.sleep(1000);
		// adventurePage.categoryClearButton.click();
		// //Thread.sleep(1000);

		// wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));
		// Thread.sleep(1000);
		// sa.assertTrue(adventurePage.getResultCount()==Integer.parseInt(unselectedFilterResult), "more or less no. number of adventure found");
		// System.out.println("Without Filter : " + adventurePage.getResultCount());
		
		sa.assertAll();
    }


    @AfterClass(alwaysRun = true, enabled = true)
	public void closeDriver() {
		System.out.println("Quit Driver");
			driver.close();
            driver.quit();
    }
}
