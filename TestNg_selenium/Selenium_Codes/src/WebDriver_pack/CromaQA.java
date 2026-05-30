package WebDriver_pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CromaQA {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		
		
	    driver.get("https://www.croma.com/");
	    
	    driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div/div[6]/div[2]/div[5]/div[1]/a")).click();
	  
	    Thread.sleep(4000);
	    driver.quit();
	    
	    

	}

}
