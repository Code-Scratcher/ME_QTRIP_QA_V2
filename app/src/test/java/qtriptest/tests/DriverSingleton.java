package qtriptest.tests;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverSingleton {
    private static RemoteWebDriver driver = null;

    private DriverSingleton() {
    }

    public static RemoteWebDriver createDriver() throws MalformedURLException {
        //System.out.println("Initializing driver .... ");
		final DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(BrowserType.CHROME);
		driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);
        return driver;
    }

    public static void closeDriver() {
        if(driver!=null){
            driver.close();
            driver.quit();
        }
    }
}
