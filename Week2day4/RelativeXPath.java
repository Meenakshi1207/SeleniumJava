package Week2day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import com.sun.tools.javac.util.Options;

public class RelativeXPath{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeOptions options = new ChromeOptions();//Customize for the particular window
		options.addArguments("guest");
		ChromeDriver driver1 = new ChromeDriver(options);//Launch the browser
		driver1.get("http://leaftaps.com/opentaps");
		driver1.manage().window().maximize();//Maximize the window
		driver1.findElement(By.xpath("//input[@id = 'username']")).sendKeys("DemoSalesManager");
		driver1.findElement(By.xpath("//input[@id = 'password']")).sendKeys("crmsfa");
		driver1.findElement(By.xpath("//input[@class = 'decorativeSubmit']")).click();
		System.out.println("Application Launched Successfully");
		Thread.sleep(300);
		driver1.close();

	}
}