package Week2day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class CreateAccount {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();//Customize for the particular window
		options.addArguments("guest");
		ChromeDriver driver1 = new ChromeDriver(options);//Launch the browser
		driver1.get("http://leaftaps.com/opentaps");
		driver1.manage().window().maximize();//Maximize the window
		
		driver1.findElement(By.id("username")).sendKeys("DemoSalesManager");
		driver1.findElement(By.id("password")).sendKeys("crmsfa");
		driver1.findElement(By.className("decorativeSubmit")).click();
		System.out.println("Application Launched Successfully");
		
		driver1.findElement(By.linkText("CRM/SFA")).click();
		driver1.findElement(By.linkText("Accounts")).click();
		driver1.findElement(By.linkText("Create Account")).click();
		
		driver1.findElement(By.id("accountName")).sendKeys("Testleaf-10Oct");
		driver1.findElement(By.name("description")).sendKeys("Selenium Automation Tester");
		
		WebElement dropDown = driver1.findElement(By.name("industryEnumId"));
		Select opt = new Select(dropDown);
		opt.selectByValue("IND_SOFTWARE");
		
		WebElement dropDown1 = driver1.findElement(By.name("ownershipEnumId"));
		Select opt1 = new Select(dropDown1);
		opt1.selectByVisibleText("S-Corporation");
		
		WebElement dropDown11 = driver1.findElement(By.name("dataSourceId"));
		Select opt11 = new Select(dropDown11);
		opt11.selectByValue("LEAD_EMPLOYEE");
		
		WebElement dropDown111 = driver1.findElement(By.name("marketingCampaignId"));
		Select opt111 = new Select(dropDown111);
		opt111.selectByIndex(5);
		
		WebElement dropDown1111 = driver1.findElement(By.id("generalStateProvinceGeoId"));
		Select opt1111 = new Select(dropDown1111);
		opt1111.selectByValue("TX");
		
		driver1.findElement(By.className("smallSubmit")).click();
		System.out.println("Created Lead");
		
		String viewLead = driver1.getTitle();

		System.out.println("Current Tile of the Browser is " + viewLead );
		Thread.sleep(3000);
		driver1.close();	
	}

}
