package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class HistoryPage {
    RemoteWebDriver driver = null;
    String historyPageURL = "https://qtripdynamic-qa-frontend.vercel.app/pages/adventures/reservations/index.html";

    public HistoryPage(RemoteWebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(xpath = "//tbody/tr")
    public List<WebElement> reservationDetailsElements;

    public String getReservations(String guestbookingName){
        try {
            String reservationTransactionId = null;
            for(WebElement reservationDetailsElement : reservationDetailsElements){
                String transactionID = reservationDetailsElement.findElement(By.xpath("./th")).getText();
                // System.out.println("transactionID (Inside HistorPage.getReservations()) :" + transactionID);
                String bookingName = reservationDetailsElement.findElement(By.xpath("./td[1]")).getText();
                // System.out.println("bookingName (Inside HistorPage.getReservations()) :" + bookingName); 
                String Adventure = reservationDetailsElement.findElement(By.xpath("./td[2]")).getText();
                //System.out.println("Adventure" + Adventure);
                String persons = reservationDetailsElement.findElement(By.xpath("./td[3]")).getText();
                //System.out.println("Person(s)" + persons);
                String date = reservationDetailsElement.findElement(By.xpath("./td[4]")).getText();
                //System.out.println("Date" + date);
                String price = reservationDetailsElement.findElement(By.xpath("./td[5]")).getText();
                //System.out.println("Price" + price);
                String bookingTimeString = reservationDetailsElement.findElement(By.xpath("./td[6]")).getText();
                //System.out.println("Booking Time" + bookingTimeString);
                if(bookingName.equalsIgnoreCase(guestbookingName)){
                    reservationTransactionId = transactionID;
                }
            }
            return reservationTransactionId;
        } catch (Exception e) {
            //TODO: handle exception
            System.err.println(e);
            return "";
        }
    }

    public Boolean cancelReservation(String transactionID) {
        try {
            for (WebElement reservationDetailsElement : reservationDetailsElements) {
                if(reservationDetailsElement.findElement(By.xpath("./th")).getText().equals(transactionID)){
                    reservationDetailsElement.findElement(By.xpath("./td[8]//button[contains(text(),'Cancel')]")).click();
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

    public Boolean visitAdventure(String transactionID) {
        try {
            for (WebElement reservationDetailsElement : reservationDetailsElements) {
                if(reservationDetailsElement.findElement(By.xpath("./th")).getText().equals(transactionID)){
                    reservationDetailsElement.findElement(By.xpath("./td[7]//a[contains(text(),'Visit Adventure')]")).click();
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
}