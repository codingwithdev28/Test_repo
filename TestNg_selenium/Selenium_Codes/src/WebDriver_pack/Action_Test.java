package WebDriver_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
        WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
	/*	driver.get("https://demoqa.com/buttons");
		
		//Double Click
		WebElement dc=driver.findElement(By.id("doubleClickBtn"));
		
		Thread.sleep(1000);
		
		Actions ac= new Actions(driver);
		
		ac.doubleClick(dc).perform();
		
		Thread.sleep(1000);
		
		
        //Right CLick
		WebElement rc=driver.findElement(By.id("rightClickBtn"));
		
		Thread.sleep(1000);
		
		ac.contextClick(rc).perform();
		
	    Thread.sleep(1000);
		
		//Dynamic Click
        WebElement dcc=driver.findElement(By.xpath("(//button[@class=\"btn btn-primary\"])[3]"));
		
		ac.moveToElement(dcc).click().perform();
		
		Thread.sleep(1000);
		
		*/
		driver.get("https://demoqa.com/droppable");
        WebElement sr=driver.findElement(By.id("draggable"));
        WebElement tg=driver.findElement(By.id("droppable"));
        Actions ac=new Actions(driver);
        Thread.sleep(5000);
        ac.dragAndDrop(sr, tg).perform();
        Thread.sleep(2000);
        
//        driver.get("https://testautomationpractice.blogspot.com/");
//        WebElement sr=driver.findElement(By.xpath("(//span[@class=\"ui-slider-handle ui-corner-all ui-state-default\"])[1]"));
//        WebElement tg=driver.findElement(By.id("droppable"));
//        Actions act=new Actions(driver);
//        Thread.sleep(2000);
//        ac.dragAndDropBy(sr, 0, 200).perform();// move right
//        Thread.sleep(2000);
//        ac.dragAndDropBy(sr, -20, 0).perform();// move left
//        Thread.sleep(2000);
       // WebElement moc=driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button"));
       // Thread.sleep(2000);
        //ac.moveToElement(moc).perform();
        //Thread.sleep(2000);
        
        
        driver.close();

}

}

		
	