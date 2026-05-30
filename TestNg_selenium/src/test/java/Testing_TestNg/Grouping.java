package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class Grouping {
	
		WebDriver driver;
		WebDriverWait wait;
		JavascriptExecutor js;
		
	  @Test(groups = {"smoke"})
	  public void textfield() {
		  
		  System.out.println("Smoke Test Started : TextField");
		   
		  WebElement fname=driver.findElement(By.id("name"));
			fname.click();
			fname.sendKeys("Chirantan Dev");
			
			driver.findElement(By.id("email")).sendKeys("chirantandeo003@gmail.com");
		
			driver.findElement(By.id("phone")).sendKeys("9717938078");
			driver.findElement(By.id("textarea")).sendKeys("DDA Flats,Uttam nagar,New Delhi,110059");
			
			 System.out.println("Smoke Test Passed : TextField");
	  }
	  
	  @Test(groups = {"smoke"})
	  public void textfield2() {
		  
		  System.out.println("Smoke Test Started : TextField2");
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
			
			System.out.println("Smoke Test Passed : TextField2");
			
		  
	  }
	  @Test(groups = {"regression"})
	  public void dates() {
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
			
			
	  }
	  @Test(groups = {"regression"})
	  public void upload() {
		  WebElement img=driver.findElement(By.id("singleFileInput"));
			img.sendKeys("C:\\Users\\PC\\OneDrive\\Desktop\\Installing IDE.pdf");
			
			
			WebElement img1=driver.findElement(By.id("multipleFilesInput"));
			img1.sendKeys("C:\\Users\\PC\\Downloads\\LipReading_Research_Paper.docx\n" +"C:\\Users\\PC\\OneDrive\\Desktop\\IMG_0126.JPG");
			
			System.out.println("We can upload single and multiple files at a time.");
		  
	  }
	  
	  @Test(groups = {"regression"})
	  public void table() throws InterruptedException {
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
		  
	  }
	  
	  @Test(groups = {"regression"})
	  public void writing_text() {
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
		  
	  }
	  
	  @Test(groups = {"regression"})
	  public void Alerts() throws InterruptedException {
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
	  }
	  
	  @Test(groups = {"regression"})
	  public void Actions() throws InterruptedException {
		  WebElement sr=driver.findElement(By.id("draggable"));
		     WebElement tg=driver.findElement(By.id("droppable"));
		     Thread.sleep(2000);
		     Actions ac= new Actions(driver);
		     ac.dragAndDrop(sr, tg).perform();
		     
		     WebElement dd=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
		     Thread.sleep(2000);
		     ac.dragAndDropBy(dd,50,0).perform();
	  }

	  @BeforeTest(alwaysRun = true)
	  public void beforeTest() {
		  
		    driver =  new ChromeDriver();
			js=(JavascriptExecutor)driver;
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			wait= new WebDriverWait(driver, Duration.ofSeconds(15));
			
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
	  }

	  @AfterTest(alwaysRun = true)
	  public void afterTest() {
		  System.out.println("Successfully Done");
		  driver.close();
	  }

	}

