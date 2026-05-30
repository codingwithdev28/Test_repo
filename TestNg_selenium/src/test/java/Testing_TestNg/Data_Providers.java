package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;

public class Data_Providers {
	
	WebDriver driver;
	
  @DataProvider(name = "browsers")
    public Object[][] dp() {

        return new Object[][] {

                { "chrome" },
                { "firefox" },
                { "edge" }

        };
    }
  @Test(dataProvider = "browsers")
  public void crossbrowser_test(String browser)
	            throws InterruptedException {

	      
	        if (browser.equalsIgnoreCase("chrome")) {

	            driver = new ChromeDriver();
	        }

	       
	        else if (browser.equalsIgnoreCase("firefox")) {

	            driver = new FirefoxDriver();
	        }

	       
	        else if (browser.equalsIgnoreCase("edge")) {

	            driver = new EdgeDriver();
	        }

	       
	        driver.manage().window().maximize();

	        
	        driver.manage().timeouts()
	                .implicitlyWait(Duration.ofSeconds(5));

	       
	        driver.get("https://www.selenium.dev/");

	        System.out.println(
	                "Browser Opened : " + browser);

	        System.out.println(
	                "Title : " + driver.getTitle());

	        Thread.sleep(3000);

	        
	        driver.quit();

	        System.out.println(
	                "Browser Closed : " + browser);
	    }
	
	  
  
  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

}
