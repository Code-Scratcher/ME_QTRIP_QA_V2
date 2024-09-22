package qtriptest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    RemoteWebDriver driver = null;
    String loginPageURL = "https://qtripdynamic-qa-frontend.vercel.app/pages/login/";

    public LoginPage(RemoteWebDriver driver) {
        this.driver = driver ;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(id = "floatingInput")
    WebElement userNameInpuElement;

    @FindBy(id = "floatingPassword")
    WebElement passwordInpuElement;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButtonElement;
    
    public Boolean navigateToLoginPage() throws InterruptedException {
        try {
            if(!this.driver.getCurrentUrl().equals(loginPageURL)) {
                this.driver.get(loginPageURL);
            }
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean performLogin(String userName, String password) throws InterruptedException {
        try {
            userNameInpuElement.sendKeys(userName);
            passwordInpuElement.sendKeys(password);
            loginButtonElement.click();

            // WebDriverWait wait = new WebDriverWait(driver, 10);
            // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='navbarNavDropdown']//div[text()='Logout']")));

            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }
}
