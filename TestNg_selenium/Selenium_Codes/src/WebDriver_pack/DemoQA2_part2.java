package WebDriver_pack;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoQA2_part2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver =  new ChromeDriver();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("The Tajmahal");
		driver.findElement(By.className("wikipedia-search-button")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"HTML5\"]/div[1]/button")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("alertBtn")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		driver.findElement(By.id("confirmBtn")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		
		driver.findElement(By.id("promptBtn")).click();
		Alert alert=driver.switchTo().alert();
		Thread.sleep(2000);
		alert.sendKeys("Chirantan Dev");
		Thread.sleep(2000);
		alert.accept();
		
		
		js.executeScript("window.scrollBy(0,700)");
		
		String parentWindow = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//*[@id=\"HTML4\"]/div[1]/button")).click();
		
		
		Set<String> allWindows = driver.getWindowHandles();

       
        for(String window : allWindows)
        {
            if(!window.equals(parentWindow))
            {
                driver.switchTo().window(window);
                Thread.sleep(5000);
                js.executeScript("window.scrollBy(0,1000)");
                Thread.sleep(4000);
                js.executeScript("window.scrollBy(0,-1000)");
                Thread.sleep(2000);
                driver.close();
            }
        }
        
        driver.switchTo().window(parentWindow);
        
        driver.findElement(By.id("PopUp")).click();

        Thread.sleep(3000);

        ArrayList<String> windows =
                new ArrayList<>(driver.getWindowHandles());

        
        for(int i = 1; i < windows.size(); i++)
        {
            driver.switchTo().window(windows.get(i));

            System.out.println("Popup Title :"+ driver.getTitle());

            Thread.sleep(2000);

            
            driver.close();
        }

        
        driver.switchTo().window(parentWindow);
		
        WebElement dp=driver.findElement(By.className("dropbtn"));
        
    	Actions ac= new Actions(driver);
		ac.moveToElement(dp).perform();
		
		
		
		
		WebElement dclick=driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
		
		Actions act = new Actions(driver);

	    
	    act.doubleClick(dclick).perform();
	     
	     
	     WebElement sr=driver.findElement(By.id("draggable"));
	     WebElement tg=driver.findElement(By.id("droppable"));
	     Actions ac1=new Actions(driver);
	     Thread.sleep(2000);
	     ac1.dragAndDrop(sr, tg).perform();
	     
	     WebElement dd=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
	     Thread.sleep(2000);
	     ac1.dragAndDropBy(dd,50,0).perform();
		
		Thread.sleep(4000);
		driver.close();
		
		
		

	}

}
