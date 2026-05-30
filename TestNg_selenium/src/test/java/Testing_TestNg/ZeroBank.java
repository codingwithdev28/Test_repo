package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class ZeroBank {
	WebDriver driver;
  @Test
  public void f() throws InterruptedException {
	  
	  driver.get("http://zero.webappsecurity.com/login.html");
	  
	  POM_impl page=new POM_impl(driver);
	  page.login();
	  Thread.sleep(3000);
  }
  @BeforeTest
  public void beforeTest() {
	  driver =new ChromeDriver();
	  driver.manage().window().maximize();
  }

  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
