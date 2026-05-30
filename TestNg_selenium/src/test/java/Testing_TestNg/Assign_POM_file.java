package Testing_TestNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Assign_POM_file {
	WebDriver driver;
	WebDriverWait wait;
	By icon = By.xpath("//i[@class='fa fa-user']");
	By log= By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']");
	By email=By.id("input-email");
	By pass=By.id("input-password");
	By submit= By.xpath(" //input[@value='Login']");
	public Assign_POM_file(WebDriver driver) {
		this.driver=driver;
		wait = new WebDriverWait(driver,
                Duration.ofSeconds(15));
	}
	public void login() {
		WebElement i = wait.until(
				ExpectedConditions.visibilityOfElementLocated(icon));

	      i.click();
	      driver.findElement(log).click();
	      driver.findElement(email).sendKeys("chirantandev28@gmail.com");
	      driver.findElement(pass).sendKeys("Dev@123");
	      driver.findElement(submit).click();
	      System.out.println("Successfully Login");
	}
  @Test
  public void f() {
  }
}
