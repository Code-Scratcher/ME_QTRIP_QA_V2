package qtriptest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class SeleniumWrapper {
    // click
    public static boolean click(WebElement clickableElement, RemoteWebDriver driver) {
        try {
            if (clickableElement == null) {
                return false;
            }
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView()", clickableElement);
            clickableElement.click();
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            return false;
        }
    }
    //sendKeys
    public static boolean sendKeys(WebElement textBox, String text) {
        try {
            textBox.clear();
            textBox.sendKeys(text);
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            //System.out.println(e);
            return false;
        }
    }
    //navigateToUrl
    public static boolean navigateToUrl(RemoteWebDriver driver, String url) {
        try {
            if(!driver.getCurrentUrl().equalsIgnoreCase(url)) {
                driver.get(url);
            }
            return true;
        } catch (Exception e) {
            //TODO: handle exception
            return false;
        }  
    }
    //findElementWithRetry
    public static WebElement findElementWithRetry(By locator,int maxTries ,RemoteWebDriver driver) throws InterruptedException {
        int retryCount=0;
        //int maxTries = 3;
        while(retryCount<maxTries) {
            try {
                return driver.findElement(locator);
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                //TODO: handle exception
                retryCount++;
                if(retryCount<maxTries){
                    Thread.sleep(500);
                }
                else{
                    throw e;
                }
            }
        }
        return null;
    }  
}
