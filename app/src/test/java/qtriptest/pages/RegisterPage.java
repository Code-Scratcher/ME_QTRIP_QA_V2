package qtriptest.pages;

import java.util.UUID;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    RemoteWebDriver driver = null;
    String registerPageURL = "https://qtripdynamic-qa-frontend.vercel.app/pages/register/";
    public String lastGeneratedUsername = null;

    public RegisterPage(RemoteWebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(name = "email")
    WebElement emailElement;

    @FindBy(name = "password")
    WebElement passwordElement;

    @FindBy(name = "confirmpassword")
    WebElement confirmPasswordElement;

    @FindBy(className = "btn btn-primary btn-login")
    WebElement registerButtonElement;

    public Boolean registerUser(String username, String password, Boolean makeUserDynamic) throws InterruptedException {
        try {
            driver.get(registerPageURL);
            
            String testDataUserName;
            UUID uuid = UUID.randomUUID();
            String uuidString = uuid.toString().replace("-", "");

            if(makeUserDynamic)
                testDataUserName = username + "_" + uuidString;
            else
                testDataUserName = username;
            
            emailElement.sendKeys(testDataUserName);
            passwordElement.sendKeys(password);
            confirmPasswordElement.sendKeys(password);

            registerButtonElement.click();

            WebDriverWait wait = new WebDriverWait(driver, 10);
            if(makeUserDynamic){
                wait.until(ExpectedConditions.urlToBe("https://qtripdynamic-qa-frontend.vercel.app/pages/login"));
            }
            else
                wait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();

            this.lastGeneratedUsername = testDataUserName;

            return this.driver.getCurrentUrl().contains("/login");

        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    }

}
