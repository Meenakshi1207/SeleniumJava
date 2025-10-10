package Week2day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DemonstratingSelectclass {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();//Customize for the particular window
		options.addArguments("guest");
		ChromeDriver driver1 = new ChromeDriver(options);//Launch the browser
		driver1.get("https://en-gb.facebook.com/ ");
		driver1.manage().window().maximize();//Maximize the window
		
		driver1.findElement(By.linkText("Create new account")).click();
		driver1.findElement(By.name("firstname")).sendKeys("Testleaf");
		driver1.findElement(By.name("lastname")).sendKeys("Selenium Testing");
		
		WebElement dropDown = driver1.findElement(By.id("day"));
		Select opt = new Select(dropDown);
		opt.selectByVisibleText("11");
		
		WebElement dropDown1 = driver1.findElement(By.id("month"));
		Select opt1 = new Select(dropDown1);
		opt1.selectByValue("10");
		
		WebElement dropDown11 = driver1.findElement(By.id("year"));
		Select opt11 = new Select(dropDown11);
		opt11.selectByValue("1985");
		
		WebElement maleRadio = driver1.findElement(By.xpath("//input[@name='sex' and @value='2']"));
		maleRadio.click();
	}

}
