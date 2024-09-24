package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.AdventurePage;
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



		// Thread.sleep(1000);
		// homePage.searchCity(CityName);
		// Thread.sleep(1000);
		// wait.until(ExpectedConditions.visibilityOf(homePage.searchResultElement));
		// Thread.sleep(1000);
		// sa.assertTrue(homePage.searchResultElement.isDisplayed(), "city not found");
		// Assert.assertTrue(homePage.searchResultElement.getText().equals(CityName), "Other city found");

		// homePage.searchResultElement.click();
		// wait.until(ExpectedConditions.urlContains("/pages/adventures/"));

		// Thread.sleep(1000);
		// AdventurePage adventurePage = new AdventurePage(driver);
		// adventurePage.setFilterByDuration(durationFilter); // change substring when selecting a 1 digit duration adventure
		// wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));

		// // Thread.sleep(3000);

		// // for (WebElement adventure : adventurePage.adventuresElements) {
		// // 	WebElement dutationElement = adventure.findElement(By.xpath("./descendant::p[2]"));
		// // 	String duration = dutationElement.getText().replaceAll("[^0-9]", ""); // used regex
		// // 	sa.assertTrue(Integer.parseInt(duration)>=13, "lower duration adventure present on page");
		// // }

		// // sa.assertTrue(adventurePage.getResultCount()==3, "more or less no. number of adventure found");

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
