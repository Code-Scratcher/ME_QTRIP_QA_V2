package qtriptest.pages;

import java.util.UUID;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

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
        return true;
    }

}
