package WebDriver_pack;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class DemoQA2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver =  new ChromeDriver();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		WebElement fname=driver.findElement(By.id("name"));
		fname.click();
		fname.sendKeys("Chirantan Dev");
		
		driver.findElement(By.id("email")).sendKeys("chirantandeo003@gmail.com");
	
		driver.findElement(By.id("phone")).sendKeys("9717938078");
		driver.findElement(By.id("textarea")).sendKeys("DDA Flats,Uttam nagar,New Delhi,110059");
		
		
		driver.findElement(By.id("male")).click();
		
		driver.findElement(By.id("monday")).click();
		driver.findElement(By.id("thursday")).click();
		driver.findElement(By.id("saturday")).click();
		
		driver.findElement(By.id("country")).sendKeys("India");
		
		System.out.println("All Text field got filled.");
		
		TakesScreenshot tc=(TakesScreenshot)driver;
		File sc=tc.getScreenshotAs(OutputType.FILE);
		
		File dest=new File("DemoQAform2.png");
	    FileHandler.copy(sc, dest);
		
		System.out.println("Screenshot taken and stored in same project.");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"colors\"]/option[5]")).click();
		
		//driver.findElement(By.xpath("//*[@id="animals"]/option[8]")).click();
		WebElement animal = driver.findElement(By.id("animals"));

		Select sl = new Select(animal);

		sl.selectByIndex(7);
		
		System.out.println("We have selected colour and animal.");
		
		driver.findElement(By.id("txtDate")).click();
		
		WebElement year = driver.findElement(By.className("ui-datepicker-year"));
		Select yr = new Select(year);
		yr.selectByVisibleText("2025");
		
		WebElement month = driver.findElement(By.className("ui-datepicker-month"));
		Select mt = new Select(month);
		mt.selectByVisibleText("Sep");
		
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[7]/a")).click();
		

		driver.findElement(By.id("start-date")).sendKeys("10/21/2020");
		
		driver.findElement(By.id("end-date")).sendKeys("07/18/2025");
		
		driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[8]/button")).click();
		
		System.out.println("All type of dates selected.");
		
	
		WebElement img=driver.findElement(By.id("singleFileInput"));
		img.sendKeys("C:\\Users\\PC\\OneDrive\\Desktop\\Installing IDE.pdf");
		
		
		WebElement img1=driver.findElement(By.id("multipleFilesInput"));
		img1.sendKeys("C:\\Users\\PC\\Downloads\\LipReading_Research_Paper.docx\n" +"C:\\Users\\PC\\OneDrive\\Desktop\\IMG_0126.JPG");
		
		System.out.println("We can upload single and multiple files at a time.");
		
		
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[2]/a")).click();
		
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[4]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[3]/td[4]/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[3]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[5]/td[4]/input")).click();
		Thread.sleep(3000);
		
		System.out.println("All Buttons are working properly.");
		
		driver.findElement(By.name("input1")).sendKeys("This form is filled by fully Automation");
		driver.findElement(By.xpath("//*[@id=\"btn1\"]")).click();
		driver.findElement(By.name("input2")).sendKeys("Yes. Even if you do not select “Use GST Invoice,” you will still get a normal invoice/bill for your order. So for regular personal buying, you can simply continue without selecting GST invoice.");
		driver.findElement(By.xpath("//*[@id=\"btn2\"]")).click();
		driver.findElement(By.name("input3")).sendKeys("Technology has transformed the way people communicate, learn, and work in"
		                                               +"everyday life. From smartphones and online education to digital payments and"
				                                       +" artificial intelligence, modern innovations have made tasks faster and more"
		                                               +" convenient. Students can access learning materials from anywhere, businesses"
				                                       +" can connect with customers globally, and families can stay connected through"
		                                               +" video calls and social media. However, responsible use of technology is equally"
				                                       +" important, as excessive dependence on digital devices can affect productivity"
		                                               +" and health. When used wisely, technology becomes a powerful tool that improves"
				                                       +" efficiency, creativity, and overall quality of life.");
		driver.findElement(By.xpath("//*[@id=\"btn3\"]")).click();
		
		System.out.println("Text are filled in text Area.");
		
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
		
		System.out.println("All types of alert buttons are working.");
		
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

        
        System.out.println("These are PopUps.");
        
        driver.switchTo().window(parentWindow);
		
        WebElement dp=driver.findElement(By.className("dropbtn"));
        
    	Actions ac= new Actions(driver);
		ac.moveToElement(dp).perform();
		
		
		
		
		WebElement dclick=driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
		
		Actions act = new Actions(driver);

	    
	    act.doubleClick(dclick).perform();
	     
	     
	     WebElement sr=driver.findElement(By.id("draggable"));
	     WebElement tg=driver.findElement(By.id("droppable"));
	     Thread.sleep(2000);
	     ac.dragAndDrop(sr, tg).perform();
	     
	     
	     
	     WebElement dd=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
	     Thread.sleep(2000);
	     ac.dragAndDropBy(dd,50,0).perform();
		
	     System.out.println("All Actions (double click, right click, mouse over , slider, drag and\r\n"
	     		+ "drop, dynamic click) are done.");
		Thread.sleep(5000);
		
		driver.quit();

	}

}
