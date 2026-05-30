package WebDriver_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestField {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(3000);
		String expectedtitle="Selenium Download";
		String actualtitle=driver.getTitle();
		System.out.println("Expected TItle"+ expectedtitle);
		System.out.println("Actual Title is"+actualtitle);
		if(expectedtitle.equals(actualtitle)) {
			System.out.println("Tittle validation pass");
		}
		else
			System.out.println("Title validation fails");
		Thread.sleep(3000);
		driver.close();
		
//		driver.findElement(By.id("Layer_1")).click();
//		Thread.sleep(3000);
//		driver.close();

	}

}
