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

public class Tira_Beauty_TestNG_POM {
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
  @Test
  public void logins() throws InterruptedException {
	  
	  Tira_Beauty_POM_impl page=new Tira_Beauty_POM_impl(driver);
		  page.login();
		  Thread.sleep(3000);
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

    	 Tira_Beauty_POM_impl page=new Tira_Beauty_POM_impl(driver);
		  page.search(product);
		  Thread.sleep(3000);

      

    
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
  
  
  
 
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

 
  

}
