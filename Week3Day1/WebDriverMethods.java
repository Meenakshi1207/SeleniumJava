package Week3Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriver;

public class WebDriverMethods {
	public static void main(String[] args, @Nullable String domAttribute, WebElement element) {
		//webDriver Methods
		//.getCurrentUrl();
		//.getAttribute();--fetch the values which is present inside the attributeisEDOM Page
		//.isEnabled();
		//isDisabled();
		ChromeOptions options = new ChromeOptions();//Customize for the particular window
		options.addArguments("guest");
		ChromeDriver driver1 = new ChromeDriver(options);//Launch the browser
		driver1.get("http://leaftaps.com/opentaps");
		driver1.manage().window().maximize();//Maximize the window
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//Printing the Title
		String title = driver1.getTitle();
		System.out.println(title);
		
		if (title.contains("Check")) {
			System.out.println("It contains the value - 'CHECK'" );
		}else {
			System.out.println("It doesnt contains the value - 'CHECK' " );
		}
		
		//Current Url(); of the page
		String currentUrl = driver1.getCurrentUrl();
		System.out.println(currentUrl);	
		
		//.getText();
		String text = driver1.findElement(By.xpath("//label[text()='Username']")).getText();
		System.out.println(text);
		
		//.getAttribute getDomAttribute
		driver1.findElement(By.xpath("//input[@id='password']")).getAttribute(text);//Depreciated
		domAttribute = driver1.findElement(By.xpath("//input[@id='password']")).getDomAttribute("type");
		System.out.println(domAttribute);
		
		//.isEnabled();
		boolean displayed = driver1.findElement(By.xpath("//input[@id='password']")).isDisplayed();
		System.out.println(displayed);
	}

}
