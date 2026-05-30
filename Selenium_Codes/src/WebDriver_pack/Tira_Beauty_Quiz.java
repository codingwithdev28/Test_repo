package WebDriver_pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Tira_Beauty_Quiz {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		driver.manage().window().maximize();
        
		driver.get("https://www.tirabeauty.com/");
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15));
		
		WebElement login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[2]/div[1]/div/div[1]/div/div/div/p/span/span")));
		login.click();
		Thread.sleep(3000);
		driver.findElement(By.id("mobile-number-input")).sendKeys("9717938078");
		
		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.className("checkbox--wrbh3")));

		js.executeScript("arguments[0].click();", checkbox);

		Thread.sleep(2000);

		WebElement sendOtp = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Send OTP')]")));

		sendOtp.click();
		
		driver.findElement(By.xpath("//div[@class='l1Category--TWugd']//a[normalize-space()='For You']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='quizStateMessage--oJvXH']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Retake Quiz']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("//body/div[@id='app']/div[@class='provider']/div[@id='main-content']/div[@id='section_677dba154c884aff4c314449']/div[@class='sectionExtensionRoot--tyyTr mediumBanner--XMQme']/div[@data-extension='[]']/div[@id='profile-builder']/div/div[@class='quizContainer--WgO4N false false false']/div[@class='sliderWrapperPb--UgKrJ slide-wrapper false']/div[@class='sliderContentPb--bTv7S slider-content false']/div[@class='questionContainer--poB8E']/div[@class='quizSection--xfmWN']/div[@class='questionSection--oKvXU']/div[@class='singleSelectContainer--DKVfm']/div[1]/div[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btnPrimary--ScyKk ']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='section_677dba154c884aff4c314449']//div[3]//div[1]//div[1]//span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(@class,'btnPrimary--ScyKk')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='sliderContentPb--bTv7S slider-content false']//div[3]//div[1]//div[1]//span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(@class,'btnPrimary--ScyKk')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='section_677dba154c884aff4c314449']//div[6]//div[1]//div[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(@class,'btnPrimary--ScyKk')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='section_677dba154c884aff4c314449']//div[9]//div[1]//div[1]//span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(@class,'btnPrimary--ScyKk')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btnPrimary--ScyKk']")).click();
		
		driver.close();

	}

}
