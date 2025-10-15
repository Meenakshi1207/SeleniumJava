package Week2Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LearnLocators {

	public static void main(String[] args) throws InterruptedException {
		//Used to Handle the Chrome Notification in the browser:
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		
		ChromeDriver driver=new ChromeDriver(options); //Object method and assigning the class
		driver.manage().window().maximize();//Maximize the window
		driver.get("http://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("testleaf.2023@gmail.com	");
		driver.findElement(By.id("pass")).sendKeys("Tuna@321");
		driver.findElement(By.name("login")).click();
		
		//to get the Title of the page
		String title = driver.getTitle();
		System.out.println(title);
		//Freeze the line of code within 3000ms
		Thread.sleep(3000);
		//Close the driver
		driver.close();
	}

}
