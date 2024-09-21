package qtriptest.tests;

import qtriptest.pages.LoginPage;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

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
        return driver;
    }


    @Test(description = "For testing user login", enabled = true)
    public static void testCase() throws InterruptedException{

        LoginPage login = new LoginPage(driver);
        login.navigateToLoginPage();
    }

    @AfterClass(alwaysRun = true, enabled = true)
	public void closeDriver() {
        if(driver!=null){
            driver.close();
            driver.quit();
        }
    }

}
