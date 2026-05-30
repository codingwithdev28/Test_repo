package WebDriver_pack;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoQA {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver =  new ChromeDriver();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		driver.get("https://demoqa.com/automation-practice-form");
		
		driver.manage().window().maximize();
		
		WebElement fname=driver.findElement(By.id("firstName"));
		fname.click();
		fname.sendKeys("Chirantan");
		
		driver.findElement(By.id("lastName")).sendKeys("Dev");
		driver.findElement(By.id("userEmail")).sendKeys("chirantandeo003@gmail.com");
		driver.findElement(By.id("gender-radio-1")).click();
		driver.findElement(By.id("userNumber")).sendKeys("9717938078");
		
		js.executeScript("window.scrollBy(0,900)");
		//How to select date of birth
		driver.findElement(By.id("dateOfBirthInput")).click();
		
		WebElement yr=driver.findElement(By.className("react-datepicker__year-select"));
		Select sl=new Select(yr);
		sl.selectByIndex(103);
		
		WebElement mt=driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[1]/div/div[1]/select"));
		Select sl1=new Select(mt);
		sl1.selectByValue("1");
		
		driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[2]/div[2]/div[5]/div[6]")).click();
		
		
		
		WebElement sub=driver.findElement(By.id("subjectsInput"));
		sub.click();
		sub.sendKeys("Com");
		sub.sendKeys(Keys.ENTER);
		sub.sendKeys("Com");
		sub.sendKeys(Keys.ARROW_DOWN);
		sub.sendKeys(Keys.ENTER);
		sub.sendKeys("Ch");
		sub.sendKeys(Keys.ENTER);
		
		driver.findElement(By.id("hobbies-checkbox-1")).click();
		driver.findElement(By.id("hobbies-checkbox-3")).click();
		
		WebElement img=driver.findElement(By.id("uploadPicture"));
		img.sendKeys("C:\\Users\\PC\\Desktop\\IMG_0126.JPG");
		
		driver.findElement(By.id("currentAddress")).sendKeys("DDA Flats,Uttam nagar,New Delhi,110059");
		
		
		WebElement state = driver.findElement(By.id("react-select-3-input"));

		state.sendKeys("NCR");
		state.sendKeys(Keys.ENTER);
		
		WebElement city = driver.findElement(By.id("react-select-4-input"));

		city.sendKeys("Del");
		city.sendKeys(Keys.ENTER);
		
		driver.findElement(By.id("submit")).click();
		
		TakesScreenshot tc=(TakesScreenshot)driver;
		File sc=tc.getScreenshotAs(OutputType.FILE);
		
		File dest=new File("DemoQAform.png");
	    FileHandler.copy(sc, dest);
		
		Thread.sleep(5000);
		
		driver.quit();


	}

}
