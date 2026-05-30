package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Data_provider_Zero_Bank {
	
	WebDriver driver;
		
	@DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {

                {"admin", "admin123"},
                {"user", "user123"},
                {"test", "test123"}

        };
    }
	
	
  @Test(dataProvider = "loginData")
  public void f(String username, String password) throws InterruptedException {
	  

	        WebElement user = driver.findElement(By.id("user_login"));
	        user.clear();
	        user.sendKeys(username);

	        
	        WebElement pass = driver.findElement(By.id("user_password"));
	        pass.clear();
	        pass.sendKeys(password);

	        
	        driver.findElement(By.name("submit")).click();

	        Thread.sleep(2000);

	        System.out.println("Login tested with Username: "+ username + " and Password: " + password);
	  
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
      driver.manage().window().maximize();

      // Open login page
      driver.get("http://zero.webappsecurity.com/login.html");
  }

  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
