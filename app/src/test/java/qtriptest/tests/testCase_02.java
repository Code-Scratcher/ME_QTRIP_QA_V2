package qtriptest.tests;

import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.ReportSingleton;
import qtriptest.SeleniumWrapper;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HomePage;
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

public class testCase_02 {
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

	@Test(description = "For testing Search and filter functionality", groups = {"Search and Filter flow"}, dataProvider = "data-provider",dataProviderClass = DP.class, enabled = true, priority = 2)
    public static void TestCase02(
	String CityName, 
	String categoryFilter, 
	String durationFilter, 
	String selectedFilterResult, 
	String unselectedFilterResult) throws InterruptedException
	{
		ExtentTest test = report.createTest("TestCase02-Qtrip","For testing Search and filter functionality");
		
		SoftAssert sa = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		HomePage homePage = new HomePage(driver);
		homePage.navigateToHomePage();

		Thread.sleep(1000);
		homePage.searchCity("Bhubaneswar");
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(homePage.noCityFoundElement));
		Thread.sleep(1000);
		sa.assertTrue(homePage.noCityFoundElement.isDisplayed(), "no city found is not displayed");
		if(homePage.noCityFoundElement.isDisplayed()){
			test.log(Status.PASS, "Test Passed : "+"\"no city found\" is displayed");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"\"no city found\" is not displayed");
		}


		Thread.sleep(1000);
		homePage.searchCity(CityName);
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(homePage.searchResultElement));
		Thread.sleep(1000);
		sa.assertTrue(homePage.searchResultElement.isDisplayed(), "city not found");
		Assert.assertTrue(homePage.searchResultElement.getText().equals(CityName), "Other city found");
		if(homePage.searchResultElement.getText().equals(CityName)){
			test.log(Status.PASS, "Test Passed : "+" Correct city is displayed");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"other city or no city name is not displayed");
		}

		homePage.searchResultElement.click();
		wait.until(ExpectedConditions.urlContains("/pages/adventures/"));

		Thread.sleep(1000);
		AdventurePage adventurePage = new AdventurePage(driver);
		adventurePage.setFilterByDuration(durationFilter); // change substring when selecting a 1 digit duration adventure
		wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));

		// Thread.sleep(3000);

		// for (WebElement adventure : adventurePage.adventuresElements) {
		// 	WebElement dutationElement = adventure.findElement(By.xpath("./descendant::p[2]"));
		// 	String duration = dutationElement.getText().replaceAll("[^0-9]", ""); // used regex
		// 	sa.assertTrue(Integer.parseInt(duration)>=13, "lower duration adventure present on page");
		// }

		// sa.assertTrue(adventurePage.getResultCount()==3, "more or less no. number of adventure found");

		Thread.sleep(1000);
		adventurePage.setFilterByCategory(categoryFilter);
		wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));
		Thread.sleep(1000);
		// for (WebElement adventure : adventurePage.adventuresElements) {
		// 	WebElement activityTypeElement = adventure.findElement(By.xpath(".//div[@class='category-banner']"));
		// 	String activityType = activityTypeElement.getText();
		// 	sa.assertTrue(activityType.equalsIgnoreCase("Beaches"), " Non beach adventure found for beach categoty filter");
		// }
		sa.assertTrue(adventurePage.getResultCount()==Integer.parseInt(selectedFilterResult), "more or less no. number of adventure found");
		if(adventurePage.getResultCount()==Integer.parseInt(selectedFilterResult)){
			test.log(Status.PASS, "Test Passed : "+" Correct number of adventure found");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"more or less no. number of adventure found");
		}
		System.out.println("With Filter : " + adventurePage.getResultCount());
		//clearing filters
		// adventurePage.durationClearButton.click();
		SeleniumWrapper.click(adventurePage.durationClearButton, driver);
		//Thread.sleep(1000);
		// adventurePage.categoryClearButton.click();
		SeleniumWrapper.click(adventurePage.categoryClearButton, driver);
		//Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOfAllElements(adventurePage.adventuresElements));
		Thread.sleep(1000);
		sa.assertTrue(adventurePage.getResultCount()==Integer.parseInt(unselectedFilterResult), "more or less no. number of adventure found");
		if(adventurePage.getResultCount()==Integer.parseInt(unselectedFilterResult)){
			test.log(Status.PASS, "Test Passed : "+" Correct no. of adventure found");
		}
		else{
			test.log(Status.FAIL,"Test Failed : "+"more or less no. number of adventure found");
		}
		System.out.println("Without Filter : " + adventurePage.getResultCount());
		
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
