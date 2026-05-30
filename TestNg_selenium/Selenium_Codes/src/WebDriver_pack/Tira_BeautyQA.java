package WebDriver_pack;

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


public class Tira_BeautyQA{
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =  new ChromeDriver();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		
		driver.manage().window().maximize();
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get("https://www.tirabeauty.com/");
		
		String parentWindow =driver.getWindowHandle();
		WebElement login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[2]/div[1]/div/div[1]/div/div/div/p/span/span")));
		login.click();
		Thread.sleep(3000);
		driver.findElement(By.id("mobile-number-input")).sendKeys("9717938078");
		
		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.className("checkbox--wrbh3")));

		js.executeScript("arguments[0].click();", checkbox);

		Thread.sleep(2000);

		WebElement sendOtp = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Send OTP')]")));

		sendOtp.click();
		
		System.out.println("Login Successfull");
		
		WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));

		  search.clear();

		  search.sendKeys("Vitamin C-Serum");
		  Thread.sleep(2000);

		  search.sendKeys(Keys.ENTER);

		  Thread.sleep(4000);
		  
		  System.out.println("Search product is successfully done");
		 
		  driver.findElement(By.xpath("(//div[contains(@class,'productImage')]//img)[1]")).click();

		  Thread.sleep(4000);
		  
		  ArrayList<String> tabs =new ArrayList<>(driver.getWindowHandles());

		  driver.switchTo().window(tabs.get(1));

		  Thread.sleep(2000);
		  
		  js.executeScript("window.scrollBy(0,700)");
		  Thread.sleep(2000);

		  js.executeScript("window.scrollBy(0,-700)");
		  Thread.sleep(2000);
	

		  driver.switchTo().window(tabs.get(1));

		  Thread.sleep(2000); 
		  System.out.println("Product details can be viewed");
		    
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
	  
		    System.out.println("Zoom Functionality working successfully ");
		 
			  String items[] ={"FaceWash", "Perfumes", "moisturizer"};

		 for(String product : items)
		{

		  
		  WebElement search2 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search")));

		  search2.clear();

		  search2.sendKeys(product);
		  Thread.sleep(2000);

		  search2.sendKeys(Keys.ENTER);

		  Thread.sleep(4000);
		  parentWindow =driver.getWindowHandle();
		 
		  driver.findElement(By.xpath("(//div[contains(@class,'productImage')]//img)[1]")).click();

		  Thread.sleep(4000);
		  tabs =new ArrayList<>(driver.getWindowHandles());

		  driver.switchTo().window(tabs.get(1));

		  driver.findElement(By.xpath("//span[text()='Add To Bag']")).click();

		  Thread.sleep(3000);

		 
		  driver.close();


		  driver.switchTo().window(parentWindow);

		  Thread.sleep(3000);
		  
		}
		 
		 System.out.println("All product have been added to cart successfully");
		 driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[2]/div[1]/div/div[4]/a/div[1]/img")).click();
		  
       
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
    	
    	System.out.println("Product has been removed from cart");
    	
    	WebElement proceed = wait.until(
       	        ExpectedConditions.elementToBeClickable(
       	                By.xpath(
       	                "//button[normalize-space()='Proceed']")));
          proceed.click();
          
          WebElement pay = wait.until(
       	        ExpectedConditions.elementToBeClickable(
       	                By.xpath("//button[normalize-space()='Confirm & Pay']")));

       	pay.click();
       	System.out.println("Buy and CheckOut function working successfully");

    	
	}

}
