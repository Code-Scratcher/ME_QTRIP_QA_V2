package qtriptest.pages;

import java.util.List;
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

    // WebElements in logedOut state

    @FindAll({
        @FindBy(id = "autocomplete"),
        @FindBy(xpath = "//input[contains(@placeholder,'Search a City ')]")
    })
    WebElement cityInpuElement;

    @FindBy(xpath = "//*[@id='results']//*[contains(text(),'No City found')]")
    WebElement noCityFoundElement; // autocomplete search when no result available

    @FindBy(xpath = "//*[@id='results']//a[contains(text(),'')]")
    WebElement searchResultElement; // autocomplete search

    @FindBy(xpath = "//div[@class='content text-white']//a")
    List<WebElement> cityDataElement; //all city elements on Page

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//a[contains(text(),'Home')]")
    WebElement homeURLElement;

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//a[contains(text(),'Reservations')]")
    WebElement reservationsElement;

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//a[contains(text(),'Login Here')]")
    WebElement loginButtonElement;

    @FindBy(xpath = "//div[@id='navbarNavDropdown']//a[contains(text(),'Register')]")
    WebElement registerButtonElement;

    // New WebElements in LogedInState
    @FindBy(xpath = "//div[@id='navbarNavDropdown']//div[contains(text(),'Logout')]")
    WebElement logoutElement;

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

