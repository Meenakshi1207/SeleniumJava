package Week2day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DeleteLead {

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
		driver1.findElement(By.linkText("Find Leads")).click();
        driver1.findElement(By.xpath("//span[text()='Phone']")).click();
        driver1.findElement(By.name("phoneNumber")).sendKeys("087531"); 
        driver1.findElement(By.xpath("//button[text()='Find Leads']")).click();
		Thread.sleep(3000);
        WebElement firstLead = driver1.findElement(By.xpath("//div[@class='x-grid3-cell-inner x-grid3-col-partyId']/a"));
        String leadID = firstLead.getText();
        System.out.println("Captured Lead ID: " + leadID);
        firstLead.click();
        driver1.findElement(By.linkText("Delete")).click();
        driver1.findElement(By.linkText("Find Leads")).click();
        driver1.findElement(By.name("id")).sendKeys(leadID);
        driver1.findElement(By.xpath("//button[text()='Find Leads']")).click();
        Thread.sleep(2000); 
        String message = driver1.findElement(By.className("x-paging-info")).getText();
        if (message.equals("No records to display")) {
            System.out.println("Lead deletion confirmed.");
        } else {
            System.out.println("Lead not deleted. Message: " + message);
        }

        driver1.close();
	}

}
