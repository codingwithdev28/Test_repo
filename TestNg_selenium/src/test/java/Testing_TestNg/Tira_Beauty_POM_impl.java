package Testing_TestNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Tira_Beauty_POM_impl {
		WebDriver driver;
		JavascriptExecutor js;
		WebDriverWait wait;
		WebElement login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[2]/div[1]/div/div[1]/div/div/div/p/span/span")));
		By mob_no=By.id("mobile-number-input");
		By checkbox=By.className("checkbox--wrbh3");
		By OTP=By.xpath("//button[contains(text(),'Send OTP')]");
		By search =By.id("search");
		By name=By.id("");
		By email=By.id("");
		By password=By.id("");
		By confirmpass=By.id("");
		By reg=By.id("");
		
		public Tira_Beauty_POM_impl(WebDriver driver) {
			this.driver=driver;
			 wait = new WebDriverWait(driver,
		                Duration.ofSeconds(15));

		        js = (JavascriptExecutor) driver;
		}
		
		public void login() throws InterruptedException {
			login.click();
			driver.findElement(mob_no).click();
			driver.findElement(mob_no).sendKeys("9717938078");
			js=(JavascriptExecutor)driver;

			js.executeScript("arguments[0].click();", checkbox);

			Thread.sleep(2000);

			

			driver.findElement(OTP).click();
			
			
		}
		
		public void search(String product) throws InterruptedException {
			driver.findElement(search).clear();
			driver.findElement(search).click();
			driver.findElement(search).sendKeys(product);
			
		    Thread.sleep(2000);

		     
			
		}
  @Test
  public void f() {
  }
}
