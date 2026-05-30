package WebDriver_pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipKartQA {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		
		
	    driver.get("https://www.flipkart.com/");
	    
	    try {

            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button._2KpZ6l._2doB4z")));

            closePopup.click();

        } catch (Exception e) {

            System.out.println("Popup not displayed");
        }
	 
		
	   WebElement login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[2]/div/div/div/div/div/header/div[2]/div[2]/div/div/div/div/a/span")));
		
		login.click();
		
		WebElement wb=driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div/div[2]/div/form/div[1]/input"));
		wb.sendKeys("9717938078");
		wb.sendKeys(Keys.ENTER);
		
		
		WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
		search.sendKeys("Laptop");
		search.sendKeys(Keys.ENTER);
		
		
		WebElement title=driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[1]/div[2]"));
		if(title.isDisplayed()) {
			System.out.println("Tittle validation pass");
		}
		else
			System.out.println("Title validation fails");
		
		driver.quit();

	}

}
