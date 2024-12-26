package qtriptest.pages;

import java.sql.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import qtriptest.SeleniumWrapper;

public class AdventureDetailsPage {
    RemoteWebDriver driver = null;

    public AdventureDetailsPage(RemoteWebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(xpath = "//form[@id='myForm']/input[@name='name']")
    WebElement nameInputElement;
    
    @FindBy(xpath = "//form[@id='myForm']/input[@name='date']")
    WebElement dateInputElement;

    @FindBy(xpath = "//input[@name='person']")
    WebElement presonInputElement;

    @FindBy(className = "reserve-button")
    WebElement reserveButtonElement;

    @FindBy(xpath = "//*[@class='nav-link' and text()='Reservations']")
    WebElement reservationsNavUrl;

    @FindBy(id = "reserved-banner")
    WebElement reservationSuccessAlertElement;

    public void bookAdventure(String name, String date, int person) {
        // nameInputElement.clear();
        // nameInputElement.sendKeys(name);
        SeleniumWrapper.sendKeys(nameInputElement, name);

        // dateInputElement.clear();
        // dateInputElement.sendKeys(date);
        SeleniumWrapper.sendKeys(dateInputElement, date);

        // presonInputElement.clear();
        // presonInputElement.sendKeys(String.valueOf(person));
        SeleniumWrapper.sendKeys(presonInputElement, String.valueOf(person));

        // reserveButtonElement.click();
        SeleniumWrapper.click(reserveButtonElement,driver);
    }

    public Boolean isBoookingSuccessful() {
        try {
            if(reservationSuccessAlertElement != null ) { 
                return true;
            }
            else {
                return false;
            }
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public void clickReservations() {
        try {
            // reservationsNavUrl.click();
            SeleniumWrapper.click(reservationsNavUrl, driver);
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
        }
    }
}