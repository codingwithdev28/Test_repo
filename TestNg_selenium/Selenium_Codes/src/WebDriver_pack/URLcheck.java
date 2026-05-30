package WebDriver_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class URLcheck {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
				WebDriver driver = new ChromeDriver();

				driver.get("https://www.selenium.dev/downloads/");

				Thread.sleep(3000);

				String expectedURL = "https://www.selenium.dev/downloads/";

				String actualURL = driver.getCurrentUrl();

				System.out.println("Expected URL is: " + expectedURL);

				System.out.println("Actual URL is: " + actualURL);

				if(expectedURL.equals(actualURL)) {

					System.out.println("same url");

				}
				else {

					System.out.println("not same ");

				}

				Thread.sleep(3000);

				driver.close();

	}

}
