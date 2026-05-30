package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class Assignment_Day_26 {
	WebDriver driver;
	WebDriverWait wait;
 
	 @DataProvider(name = "registerData")
	    public Object[][] getData() {

	        return new Object[][] {

	                {"Chirantan", "Dev","chirantandev28@gmail.com","9717938078","Dev@123","Dev@123"}

	        };
	    }

	 @Test(dataProvider = "registerData",enabled=false)

	public void register(String name,String lname,String email,String phone,String pass,String Cpass) throws InterruptedException {
		 
		 
		 WebElement icon=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fa fa-user']")));
		 icon.click();
		 driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();

		    driver.findElement(By.id("input-firstname")).sendKeys(name);
		    driver.findElement(By.id("input-lastname")).sendKeys(lname);
		    driver.findElement(By.id("input-email")).sendKeys(email);
		    driver.findElement(By.id("input-telephone")).sendKeys(phone);
		    driver.findElement(By.id("input-password")).sendKeys(pass);
		    driver.findElement(By.id("input-confirm")).sendKeys(Cpass);
	        
	        driver.findElement(By.name("agree")).click();
	        driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/div/input[2]")).click();

	        Thread.sleep(2000);
	        System.out.println("Registration Successfully Done");
	 }
 
  @Test(priority=1)
  public void logins() throws InterruptedException {
	  
	  Assign_POM_file page=new Assign_POM_file(driver);
	  page.login();
	  Thread.sleep(2000);
	  
  }
  
  @DataProvider(name = "searchData")

 	public Object[][] getDat() throws Exception {

 	 FileInputStream file =new FileInputStream("C:\\Users\\PC\\OneDrive\\Documents\\search data.xlsx");

 	 XSSFWorkbook workbook =new XSSFWorkbook(file);

 	 XSSFSheet sheet =workbook.getSheet("Sheet1");

 	int rows = sheet.getPhysicalNumberOfRows();
 	int cols = sheet.getRow(0).getLastCellNum();

 	 Object[][] data = new Object[rows - 1][cols];

 	for (int i = 1; i < rows; i++) {

 	for (int j = 0; j < cols; j++) {

 	 data[i - 1][j] =
 	 sheet.getRow(i).getCell(j).toString();
 	 }
 	 }

 	 workbook.close();

 	return data;
 	 }
  
  @Test(dataProvider = "searchData",priority=2,enabled=false)
  public void search(String items) throws InterruptedException {
	  
	  WebElement s=driver.findElement(By.name("search"));
	  s.clear();
	  s.sendKeys(items);
	  s.sendKeys(Keys.ENTER);
	  Thread.sleep(2000);
	  System.out.println("Item search is successfull");
	  
  }
  
  @Test(priority=3)
  public void add_to_cart() throws InterruptedException {
	  
	  WebElement s=driver.findElement(By.name("search"));
	  s.clear();
	  s.sendKeys("iphone");
	  s.sendKeys(Keys.ENTER);
	  driver.findElement(By.xpath("//div[@class='product-layout product-grid col-lg-3 col-md-3 col-sm-6 col-xs-12']//button[1]")).click();
	  Thread.sleep(2000);
	  
	  WebElement h=driver.findElement(By.name("search"));
	  h.clear();
	  h.sendKeys("HP");
	  h.sendKeys(Keys.ENTER);
	  driver.findElement(By.xpath("//div[@class='button-group']//i[@class='fa fa-shopping-cart']")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//button[@id='button-cart']")).click();
	  Thread.sleep(2000);
	
	
	  
	  System.out.println("Items are added to cart");
  }
  
  @Test(priority=4)
  public void remove_from_cart() throws InterruptedException {
	  
	  driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[4]/a/i")).click();
	  Thread.sleep(3000);
	  WebElement r1=driver.findElement(By.xpath("//a[text()='iPhone']/ancestor::tr//button[contains(@data-original-title,'Remove')]"));
	  r1.click();
	  System.out.println("Some Items are removed from cart");
	  
  }
  @Test(priority=5)
  public void checkout() throws InterruptedException {
	  driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[4]/a/i")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//a[@class='btn btn-primary']")).click();
	  Thread.sleep(3000);
	  /*driver.findElement(By.id("input-payment-firstname")).sendKeys("Chirantan");
	  driver.findElement(By.id("input-payment-lastname")).sendKeys("Dev");
	  //driver.findElement(By.id("input-payment-company")).sendKeys("");
	  driver.findElement(By.id("input-payment-address-1")).sendKeys("Dwarka");
	  driver.findElement(By.id("input-payment-address-2")).sendKeys("Delhi");
	  driver.findElement(By.id("input-payment-city")).sendKeys("New Delhi");
	  driver.findElement(By.id("input-payment-postcode")).sendKeys("110059");
	  WebElement country = driver.findElement(By.id("input-payment-country"));

	  Select s = new Select(country);
      s.selectByValue("99");
      
      Thread.sleep(3000);
      
      WebElement payment = driver.findElement(By.id("input-payment-zone"));

	  Select p = new Select(payment);
	  p.selectByVisibleText("Delhi");
      
      Thread.sleep(3000);
      */
	  driver.findElement(By.id("button-payment-address")).click();
	  
	  Thread.sleep(3000);
	  driver.findElement(By.id("button-shipping-address")).click();
	  Thread.sleep(3000);
	  driver.findElement(By.id("button-shipping-method")).click();
	  Thread.sleep(3000);
	  driver.findElement(By.xpath("//input[@name='agree']")).click();
	  Thread.sleep(3000);
	  driver.findElement(By.id("button-payment-method")).click();
	  
	  
	  Thread.sleep(3000);
	  System.out.println("Checkout items are successed");
	 
	  
  }
  @Test(dependsOnMethods="checkout",priority=6)
  public void confirm_order() throws InterruptedException, IOException {
	 
	  
	  driver.findElement(By.id("button-confirm")).click();
	  Thread.sleep(5000);
	  TakesScreenshot tc=(TakesScreenshot)driver;
		File sc=tc.getScreenshotAs(OutputType.FILE);
		
		File dest=new File("Order_placed.png");
	    FileHandler.copy(sc, dest);
	    System.out.println("Your Order is Confirmed");
	    System.out.println("Here are the screenshot");
	  
	  
  }
  @Test(priority=7)
  public void logout() throws InterruptedException, IOException {
	 
	  
	  driver.findElement(By.xpath("//a[@title='My Account']")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
	  
	  System.out.println("Successfully logout after testing all functions");
	  
  }
  
  @BeforeTest(alwaysRun=true)
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://tutorialsninja.com/demo/");
	  wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	
  }
  @AfterTest(alwaysRun=true)
  public void afterTest() throws InterruptedException {
	  Thread.sleep(5000);
	  driver.close();
  }

}
