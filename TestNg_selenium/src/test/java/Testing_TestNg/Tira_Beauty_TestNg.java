package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class Tira_Beauty_TestNg {
	WebDriver driver;
	JavascriptExecutor js;
	WebDriverWait wait;
	String parentWindow;
	
  @BeforeTest(alwaysRun=true)
  public void beforeTest() {
	    driver =  new ChromeDriver();
	    js=(JavascriptExecutor)driver;
		
		
		driver.manage().window().maximize();
		
		wait= new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get("https://www.tirabeauty.com/");
		
  }
  @Test(enabled = false)
  public void login() throws InterruptedException {
	  WebElement login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[2]/div[1]/div/div[1]/div/div/div/p/span/span")));
		login.click();
		Thread.sleep(3000);
		driver.findElement(By.id("mobile-number-input")).sendKeys("9717938078");
		
		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.className("checkbox--wrbh3")));

		js.executeScript("arguments[0].click();", checkbox);

		Thread.sleep(2000);

		WebElement OTP = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Send OTP')]")));

		OTP.click();
		
		Thread.sleep(30000);
  }
  @Test
  public void multiple_search() throws InterruptedException {
	  //beauty product
	  //lipstick
	  //lip balm
	  String items[] =
          {"beauty product", "lipstick", "lip balm"};

     for(String product : items)
    {

      WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));

      search.clear();

      search.sendKeys(product);
      Thread.sleep(2000);

      search.sendKeys(Keys.ENTER);

      Thread.sleep(4000);
    }
  }
  @Test(priority=1)
  public void product_details() throws InterruptedException {
	  
	  WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));

	  search.clear();

	  search.sendKeys("Vitamin C-Serum");
	  Thread.sleep(2000);

	  search.sendKeys(Keys.ENTER);

	  Thread.sleep(4000);
	  parentWindow =driver.getWindowHandle();
	 
	  driver.findElement(By.xpath("(//div[contains(@class,'productImage')]//img)[1]")).click();

	  Thread.sleep(4000);
	  
	  ArrayList<String> tabs =new ArrayList<>(driver.getWindowHandles());

	  driver.switchTo().window(tabs.get(1));

	  Thread.sleep(2000);
	  
	  js.executeScript("window.scrollBy(0,700)");
	  Thread.sleep(2000);

	  js.executeScript("window.scrollBy(0,-700)");
	  Thread.sleep(2000);
  }
  @Test(priority=2)
  public void zoom() throws InterruptedException {
	  WebElement image = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[@class='picLoader--NmRqF']")));

	    Thread.sleep(2000);

	    
	    Actions ac = new Actions(driver);

	    ac.doubleClick(image).perform();
	    
	    System.out.println("Zoom functionality tested");

	    Thread.sleep(5000);

	    
	    driver.close();

	    
	    driver.switchTo().window(parentWindow);

  }
  @Test(priority=5)
  public void add_to_cart() throws InterruptedException {
	  String items[] =
      {"FaceWash", "Perfumes", "moisturizer"};

 for(String product : items)
{

  
  WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));

  search.clear();

  search.sendKeys(product);
  Thread.sleep(2000);

  search.sendKeys(Keys.ENTER);

  Thread.sleep(4000);
  String parentWindow =driver.getWindowHandle();
 
  driver.findElement(By.xpath("(//div[contains(@class,'productImage')]//img)[1]")).click();

  Thread.sleep(4000);
  
  ArrayList<String> tabs =new ArrayList<>(driver.getWindowHandles());

  driver.switchTo().window(tabs.get(1));

  driver.findElement(By.xpath("//span[text()='Add To Bag']")).click();

  Thread.sleep(3000);

 
  driver.close();


  driver.switchTo().window(parentWindow);

  Thread.sleep(3000);
  
}
 driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[2]/div[1]/div/div[4]/a/div[1]/img")).click();
  }
  
  @Test(priority=6)
  public void delete_cart_item() {
      WebElement remove = wait.until(
   	        ExpectedConditions.elementToBeClickable(
   	                By.xpath(
   	                "//div[contains(text(),'AJMAL Mukhallat Al Wafa')]"
   	                + "/ancestor::div[contains(@class,'bag')]"
   	                + "//button[contains(@aria-label,"
   	                + "'Decrease Quantity')]")));
      remove.click();
      
      WebElement removePopup = wait.until(
   	        ExpectedConditions.elementToBeClickable(
   	                By.xpath("//button[contains(text(),'Remove')]")));

   	removePopup.click();
  }
  
  @Test(priority=7)
  public void checkout() {
      WebElement proceed = wait.until(
   	        ExpectedConditions.elementToBeClickable(
   	                By.xpath(
   	                "//button[normalize-space()='Proceed']")));
      proceed.click();
      
      WebElement pay = wait.until(
   	        ExpectedConditions.elementToBeClickable(
   	                By.xpath("//button[normalize-space()='Confirm & Pay']")));

   	pay.click();
  }

  
  
  
 
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

 
  

}
