package Week2day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import com.sun.tools.javac.util.Options;

public class ChromeActivity {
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
		driver1.findElement(By.linkText("Leads")).click();
		driver1.findElement(By.linkText("Create Lead")).click();
		
		driver1.findElement(By.id("createLeadForm_companyName")).sendKeys("TestLeaf");
		driver1.findElement(By.id("createLeadForm_firstName")).sendKeys("Thiya");
		driver1.findElement(By.id("createLeadForm_lastName")).sendKeys("Mitthra");
		
		WebElement dropDown = driver1.findElement(By.id("createLeadForm_dataSourceId"));
		Select opt = new Select(dropDown);
		opt.selectByValue("LEAD_EMPLOYEE");
		
		WebElement dropDown1 = driver1.findElement(By.id("createLeadForm_marketingCampaignId"));
		Select opt1 = new Select(dropDown1);
		opt1.selectByValue("CATRQ_AUTOMOBILE");

		WebElement dropDown11 = driver1.findElement(By.id("createLeadForm_ownershipEnumId"));
		Select opt11 = new Select(dropDown11);
		opt11.selectByValue("OWN_CCORP");
		
		driver1.findElement(By.className("smallSubmit")).click();
		System.out.println("Created Lead");
		
		String viewLead = driver1.getTitle();

		System.out.println("Current Tile of the Browser is " + viewLead );
		Thread.sleep(3000);
		driver1.close();
	}

}
