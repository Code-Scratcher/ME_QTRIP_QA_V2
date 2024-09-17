package qtriptest.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class HomePage {
    RemoteWebDriver driver = null;
    String homePageURL = "https://qtripdynamic-qa-frontend.vercel.app/";

    public HomePage(RemoteWebDriver driver) {
        this.driver = driver ;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindAll({
        @FindBy(id = "autocomplete"),
        @FindBy(xpath = "//input[contains(@placeholder,'Search a City ')]")
    })
    WebElement cityInpuElement;

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//a[contains(text(),'Home')]")
    WebElement homeURLElement;

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//a[contains(text(),'Reservations')]")
    WebElement reservationsElement;

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//div[contains(text(),'Logout')]")
    WebElement logoutElement;

    @FindBy(xpath = "//*[@id='results']//*[contains(text(),'No City found')]")
    WebElement noCityFoundElement;

    @FindBy(xpath = "//*[@id='results']//*[contains(text(),'')]")
    WebElement searchResultElement;

    public Boolean navigateToHomePage()throws InterruptedException {
        try {
            if(!this.driver.getCurrentUrl().equals(homePageURL)) {
                this.driver.get(homePageURL);
            }
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    }

    public Boolean searchCity(String cityName)throws InterruptedException {
        try {
            cityInpuElement.sendKeys(cityName);
            return true; 
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    }

    public Boolean verifySearchResult(String cityName)throws InterruptedException {
        try {
            if(searchResultElement.getText().trim().equalsIgnoreCase(cityName)){
                return true;
            }
            else if(searchResultElement.getText().trim().equals("No City found"))
                return false;
            else
                return false;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    } 

    public Boolean clickReservation() throws InterruptedException {
        try {
            reservationsElement.click();
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    }

    public Boolean clickLogout() throws InterruptedException {
        try {
            logoutElement.click();
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    }

    public Boolean cickHome() throws InterruptedException {
        try {
            homeURLElement.click();
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println();
            return false;
        }
    }
}

