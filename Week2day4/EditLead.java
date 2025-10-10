package Week2day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.Select;

public class EditLead {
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
		
		driver1.findElement(By.xpath("//input[@id = 'createLeadForm_companyName']")).sendKeys("Testleaf3");
		driver1.findElement(By.xpath("//input[@id = 'createLeadForm_firstName']")).sendKeys("Update1");
		driver1.findElement(By.xpath("//input[@id = 'createLeadForm_lastName']")).sendKeys("activity1");
		driver1.findElement(By.xpath("//input[@id = 'createLeadForm_firstNameLocal']")).sendKeys("UpdateLead1");
		driver1.findElement(By.id("createLeadForm_departmentName")).sendKeys("Testleaf3");
		driver1.findElement(By.id("createLeadForm_description")).sendKeys("TestDes2");
		driver1.findElement(By.id("createLeadForm_primaryEmail")).sendKeys("testleaf03@gmail.com");

		
		WebElement dropDown1 = driver1.findElement(By.id("createLeadForm_generalStateProvinceGeoId"));
		Select opt = new Select(dropDown1);
		opt.selectByVisibleText("New York");
		
		driver1.findElement(By.className("smallSubmit")).click();
		System.out.println("Created Lead");
		
		driver1.findElement(By.linkText("Edit")).click();
		driver1.findElement(By.id("updateLeadForm_description")).clear();
		driver1.findElement(By.id("updateLeadForm_importantNote")).sendKeys("Cleared the Description");
		driver1.findElement(By.className("smallSubmit")).click();
		System.out.println("Updated the Lead");
		
		String viewLead = driver1.getTitle();

		System.out.println("Current Tile of the Browser is " + viewLead );
		Thread.sleep(3000);
		driver1.close();	
	}
}
