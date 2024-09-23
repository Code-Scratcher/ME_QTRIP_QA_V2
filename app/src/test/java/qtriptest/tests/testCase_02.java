package qtriptest.tests;

import qtriptest.pages.AdventurePage;
import qtriptest.pages.HomePage;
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

public class testCase_02 {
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
		final DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(BrowserType.CHROME);
		driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);
		driver.manage().window().maximize();
    }

	@Test(description = "For testing user login", enabled = true, priority = 1)
    public static void TestCase02() throws InterruptedException{
		SoftAssert sa = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();

		Thread.sleep(3000);
		homePage.searchCity("Bhubaneswar");
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(homePage.noCityFoundElement));
		Thread.sleep(1000);
		sa.assertTrue(homePage.noCityFoundElement.isDisplayed(), "no city found is not displayed");


		Thread.sleep(3000);
		homePage.searchCity("Goa");
		wait.until(ExpectedConditions.visibilityOf(homePage.searchResultElement));
		sa.assertTrue(homePage.searchResultElement.isDisplayed(), "city not found");
		Assert.assertTrue(homePage.searchResultElement.getText().equals("Goa"), "Other city found");

		homePage.searchResultElement.click();
		wait.until(ExpectedConditions.urlContains("/pages/adventures/"));

		Thread.sleep(3000);
		AdventurePage adventurePage = new AdventurePage(driver);
		adventurePage.setFilterByDuration("12+ Hours"); // change substring when selecting a 1 digit duration adventure
		wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));

		Thread.sleep(3000);

		for (WebElement adventure : adventurePage.adventuresElements) {
			WebElement dutationElement = adventure.findElement(By.xpath("./descendant::p[2]"));
			String duration = dutationElement.getText().substring(0, 2);
			sa.assertTrue(Integer.parseInt(duration)>=13, "lower duration adventure present on page");
		}

		sa.assertTrue(adventurePage.getResultCount()==3, "more or less no. number of adventure found");

		Thread.sleep(3000);
		adventurePage.setFilterByCategory("Serene Beaches");
		for (WebElement adventure : adventurePage.adventuresElements) {
			WebElement activityTypeElement = adventure.findElement(By.xpath(".//div[@class='category-banner']"));
			String activityType = activityTypeElement.getText();
			sa.assertTrue(activityType.equalsIgnoreCase("Beaches"), " Non beach adventure found for beach categoty filter");
		}
		sa.assertTrue(adventurePage.getResultCount()==1, "more or less no. number of adventure found");

		//clearing filters
		adventurePage.durationClearButton.click();
		adventurePage.categoryClearButton.click();

		wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));
		Thread.sleep(3000);
		sa.assertTrue(adventurePage.getResultCount()==11, "more or less no. number of adventure found");
		
		sa.assertAll();
    }


    @AfterClass(alwaysRun = true, enabled = true)
	public void closeDriver() {
		System.out.println("Quit Driver");
			driver.close();
            driver.quit();
    }
}
