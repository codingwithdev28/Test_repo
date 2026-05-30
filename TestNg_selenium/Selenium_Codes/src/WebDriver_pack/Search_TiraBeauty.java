package WebDriver_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Search_TiraBeauty {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.tirabeauty.com/");

		
		driver.findElement(By.id("search")).click();
		
		driver.findElement(By.id("search")).sendKeys("Eyeliner");
		Thread.sleep(2000);
		driver.findElement(By.id("search")).sendKeys(Keys.ENTER);
		Thread.sleep(6000);
		driver.close();
		

	}

}
