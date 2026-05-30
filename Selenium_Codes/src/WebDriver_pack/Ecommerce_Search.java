package WebDriver_pack;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ecommerce_Search {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/");
       

        
        driver.findElement(By.xpath("//a[@href='/products']")).click();
        System.out.println("Products Page Opened");

        Thread.sleep(3000);

        
        WebElement search = driver.findElement(By.id("search_product"));
        search.sendKeys("top");

        driver.findElement(By.id("submit_search")).click();
        System.out.println("Search Applied");

        Thread.sleep(3000);

        
        WebElement products = driver.findElement(By.xpath("//h2[contains(text(),'Searched Products')]"));

        if(products.isDisplayed()) {
            System.out.println("Search Successful");
        }

        Thread.sleep(5000);

        driver.quit();
        System.out.println("Browser Closed");
    }
}