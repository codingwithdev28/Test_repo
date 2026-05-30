package WebDriver_pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkart_Search {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            driver.manage().window().maximize();
            driver.get("https://www.flipkart.com/");

            try {
                WebElement closePopup = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//span[text()='✕']")));
                closePopup.click();
            } catch (Exception e) {
                System.out.println("Popup not displayed");
            }

            WebElement search = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("q")));

            search.sendKeys("wireless headphones");
            search.sendKeys(Keys.ENTER);

            System.out.println("Search Applied");

            Thread.sleep(5000);
           
            WebElement brand = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[contains(text(),'boAt')]")));

            brand.click();
            System.out.println("Brand Filter Applied");

            Thread.sleep(4000);
         
            WebElement rating = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[contains(text(),'4★ & above')]")));

            rating.click();

            System.out.println("Rating Filter Applied");

               Thread.sleep(5000);
               
             WebElement product = wait.until(
            	        ExpectedConditions.visibilityOfElementLocated(
            	                By.xpath("(//*[contains(text(),'wireless') or contains(text(),'headphone')])[1]")));

             if(product.isDisplayed()) {
            	    System.out.println("Filtered Products Displayed Successfully");
            	}
        
             } finally {
                        driver.quit();
                        System.out.println("Browser Closed");
             }
    }
}