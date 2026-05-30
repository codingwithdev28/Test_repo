package WebDriver_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Firstscript {

	public static void main(String[] args) throws InterruptedException {
		// steps- 1.paste url in the default browser
		//        2.verify after click on selenium logo this will redirect to home page
        
		//System.out .println("webdriver.chrome.driver"+ " ");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(3000);
		
		driver.findElement(By.id("Layer_1")).click();
		
		Thread.sleep(3000);
		
		driver.close();
		
		
	}

}
