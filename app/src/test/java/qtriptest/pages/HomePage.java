package qtriptest.pages;

import qtriptest.SeleniumWrapper;
import java.util.List;
import org.openqa.selenium.By;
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
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 20), this);
    }

    // WebElements in logedOut state

    @FindAll({
        @FindBy(id = "autocomplete"),
        @FindBy(xpath = "//input[contains(@placeholder,'Search a City ')]")
    })
    WebElement cityInpuElement;

    @FindBy(xpath = "//*[@id='results']//*[contains(text(),'No City found')]")
    public WebElement noCityFoundElement; // autocomplete search when no result available

    @FindBy(xpath = "//*[@id='results']//a[contains(text(),'')]")
    public WebElement searchResultElement; // autocomplete search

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
        SeleniumWrapper.navigateToUrl(driver, this.homePageURL);
        return true;
        // driver.get(this.homePageURL);
        // return true;
    }

    public Boolean searchCity(String cityName)throws InterruptedException {
        try {
            // cityInpuElement.clear();
            // cityInpuElement.sendKeys(cityName);
            // cityInpuElement.click();
            SeleniumWrapper.sendKeys(cityInpuElement, cityName);
            return true; 
            
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean selectCity(String cityName) throws InterruptedException {
        try {
            for(WebElement city : cityDataElement)
            {
                if(city.findElement(By.xpath(".//div[@class='tile-text text-center']/h5"))
                .getText().contains(cityName))
                {
                    // city.click();
                    SeleniumWrapper.click(city, driver);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    // use to click and search from autocomplete
    public Boolean selectCity() throws InterruptedException {
        try {
            if(!searchResultElement.getText().trim().equals("No City found")){
                // searchResultElement.click();
                SeleniumWrapper.click(searchResultElement, driver);
                return true;
            }
            return false;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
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
            System.err.println(e);
            return false;
        }
    } 

    public Boolean clickReservation() throws InterruptedException {
        try {
            // reservationsElement.click();
            SeleniumWrapper.click(reservationsElement, driver);
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean clickLogout() throws InterruptedException {
        try {
            // logoutElement.click();
            SeleniumWrapper.click(logoutElement, driver);
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean cickHome() throws InterruptedException {
        try {
            // homeURLElement.click();
            SeleniumWrapper.click(homeURLElement, driver);
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean cickRegister() throws InterruptedException {
        try {
            // registerButtonElement.click();
            SeleniumWrapper.click(registerButtonElement, driver);
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean cickLogin() throws InterruptedException {
        try {
            // loginButtonElement.click();
            SeleniumWrapper.click(loginButtonElement, driver);
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean isUserLogedIn() throws InterruptedException {
        try {
            if(logoutElement.isDisplayed())
                return true;
            else
                return false;
        } catch (Exception e) {
            //TODO: handle exception
            //System.err.println(e);
            System.out.println("Exception as logoutElement is not present in DOM");
            return false;
        }
    }

    // public Boolean isUserLogedOut() throws InterruptedException {
    //     try {
    //         if(loginButtonElement.isDisplayed())
    //             return true;
    //         else
    //             return false;
    //     } catch (Exception e) {
    //         //TODO: handle exception
    //         System.err.println(e);
    //         return false;
    //     }
    // }
}

