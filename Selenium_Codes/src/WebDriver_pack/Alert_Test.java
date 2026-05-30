package WebDriver_pack;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/alerts");
		
		//Simple alert only ask to accept only one option
		driver.findElement(By.id("alertButton")).click();
		
		Thread.sleep(2000);
		
		driver.switchTo().alert().accept();
		
		
		//Timer alert : after clicking it will wait for some time and then appear alert message/window
		
		driver.findElement(By.id("timerAlertButton")).click();
		
		Thread.sleep(7000);
		
		driver.switchTo().alert().accept();
		
		
		
		//Confirm box alert gives two option accept or decline
		
		driver.findElement(By.id("confirmButton")).click();
		
		Thread.sleep(2000);
		
		driver.switchTo().alert().dismiss();
		
		//Prompt box alert button: there is additional option to enter text
		
		driver.findElement(By.id("promtButton")).click();
		Alert alert=driver.switchTo().alert();
		
		alert.sendKeys("Close this alert box immediately");
		Thread.sleep(5000);
		alert.accept();
		
		
		Thread.sleep(3000);
		driver.close();
	

	}

}
