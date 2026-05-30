package WebDriver_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeInClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		/*driver.get("http://zero.webappsecurity.com/login.html");
		
		//driver.findElement(By.linkText("Forgot your password ?")).click();
		
		driver.findElement(By.partialLinkText("Forgot your")).click();
		*/
		
		// CSS selector:- 1.id 2.class 3.attribute 4.Multiple attribute 5.Parent class
		
		driver.get("");

	}

}
