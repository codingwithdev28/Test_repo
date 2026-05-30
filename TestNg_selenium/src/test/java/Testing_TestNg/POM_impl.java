package Testing_TestNg;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;

public class POM_impl {
	WebDriver driver;
	By user=By.id("user_login");
	By pass=By.id("user_password");
	By submitbutton=By.name("submit");
	By name=By.id("");
	By email=By.id("");
	By password=By.id("");
	By confirmpass=By.id("");
	By reg=By.id("");
	
	public POM_impl(WebDriver driver) {
		this.driver=driver;
	}
	
	public void login() {
		driver.findElement(user).click();
		driver.findElement(user).sendKeys("username");
		driver.findElement(pass).click();
		driver.findElement(pass).sendKeys("password");
		driver.findElement(submitbutton).click();
		
	}
	
	public void registration() {
		driver.findElement(name).click();
		driver.findElement(name).sendKeys("username");
		driver.findElement(email).click();
		driver.findElement(email).sendKeys("password");
		driver.findElement(password).click();
		driver.findElement(password).sendKeys("username");
		driver.findElement(confirmpass).click();
		driver.findElement(confirmpass).sendKeys("password");
		driver.findElement(reg).click();
		
	}
  @Test
  public void f() {
  }
  

}
