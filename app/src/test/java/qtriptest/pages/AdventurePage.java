package qtriptest.pages;

import qtriptest.SeleniumWrapper;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;

public class AdventurePage {
    RemoteWebDriver driver = null;
    //String adventurePageUrl = "https://qtripdynamic-qa-frontend.vercel.app/pages/adventures/?city=kolkata";
    public AdventurePage(RemoteWebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(xpath = "//select[@id='duration-select']")
    WebElement durationDropdownElement ;

    @FindBy(xpath = "//select[@id='duration-select']//parent::div//*[contains(text(),'Clear')]")
    public WebElement durationClearButton;
    
    @FindBy(xpath = "//select[@id='category-select']")
    WebElement categoryDropdownElement ;

    @FindBy(xpath = "//select[@id='category-select']//parent::div//*[contains(text(),'Clear')]")
    public WebElement categoryClearButton;

    @FindBy(id = "search-adventures")
    WebElement searchAdventuresInputElement;

    @FindBy(xpath = "//input[@id='search-adventures']//following-sibling::div[contains(text(),'Clear')]")
    public WebElement searchAdventuresClearButtonElement;

    @FindBy(xpath = "//div[@id='data']//descendant::a")
    public List<WebElement> adventuresElements;

    public Boolean setFilterByDuration(String duration) {
        try {
            Select dropDownOptions = new Select(durationDropdownElement);
            switch (duration) {
                case "0-2 Hours" :
                dropDownOptions.selectByValue("0-2");
                break;

                case "2-6 Hours" :
                dropDownOptions.selectByValue("2-6");
                break;

                case "6-12 Hours" :
                dropDownOptions.selectByValue("6-12");
                break;

                case "12+ Hours" :
                dropDownOptions.selectByValue("12-99");
                break;

                default :
                return false;
            }

            return true;

        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public Boolean setFilterByCategory(String categoty) {
        try {
            Select dropDownOptions = new Select(categoryDropdownElement);
            switch (categoty) {
                case "Cycling Routes" :
                dropDownOptions.selectByValue("Cycling");
                break;

                case "Hillside Getaways" :
                dropDownOptions.selectByValue("Hillside");
                break;

                case "Serene Beaches" :
                dropDownOptions.selectByValue("Beaches");
                break;

                case "Party Spots" :
                dropDownOptions.selectByValue("Party");
                break;

                default :
                return false;
            }

            return true;

        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return false;
        }
    }

    public int getResultCount() {
        try {
            int resultCount = 0;
            resultCount = adventuresElements.size();
            return resultCount;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return -1;
        }
    }

    public void selectAdventure(String adventureName) throws InterruptedException {
        try {
            for (WebElement adventuresElement : adventuresElements) {
                if(adventuresElement.findElement(By.xpath("./descendant::*[@class='text-left'][1]"))
                .getText()
                .equals(adventureName)){
                    // adventuresElement.click();
                    SeleniumWrapper.click(adventuresElement, driver);
                    Thread.sleep(1000);
                    break;
                }
            }
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
        }
    }
}