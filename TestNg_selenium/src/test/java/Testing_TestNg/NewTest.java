package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class NewTest {
	
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
  @Test
  public void unit1() {
	  WebElement fname=driver.findElement(By.id("name"));
		fname.click();
		fname.sendKeys("Chirantan Dev");
		
		driver.findElement(By.id("email")).sendKeys("chirantandeo003@gmail.com");
	
		driver.findElement(By.id("phone")).sendKeys("9717938078");
		driver.findElement(By.id("textarea")).sendKeys("DDA Flats,Uttam nagar,New Delhi,110059");
		
	  
  }
  
  @Test
  public void unit2() {
	    driver.findElement(By.id("male")).click();
		
		driver.findElement(By.id("monday")).click();
		driver.findElement(By.id("thursday")).click();
		driver.findElement(By.id("saturday")).click();
		
		driver.findElement(By.id("country")).sendKeys("India");
		
		
		driver.findElement(By.xpath("//*[@id=\"colors\"]/option[5]")).click();
		
		//driver.findElement(By.xpath("//*[@id="animals"]/option[8]")).click();
		WebElement animal = driver.findElement(By.id("animals"));

		Select sl = new Select(animal);

		sl.selectByIndex(7);
		
	  
  }
  
  

  @BeforeTest
  public void beforeTest() {
	  
	    driver =  new ChromeDriver();
		js=(JavascriptExecutor)driver;
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		wait= new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("Successfully Done");
	  driver.close();
  }

}

 
