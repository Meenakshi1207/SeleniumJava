package Week3Day1;

import java.time.Duration;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RadioB {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver=new ChromeDriver(options); //Object method and assigning the class
		driver.get("https://www.leafground.com/radio.xhtml");
		driver.manage().window().maximize();//Maximize the window
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
        WebElement firefoxRadio = driver.findElement(By.xpath("(//label[text()='Firefox'])"));
		firefoxRadio.click();
        System.out.println("Selected favourite browser: Firefox");
        
        boolean isSelectedAfter = driver.findElement(By.xpath("//input[@value='Chrome']")).isSelected();
        System.out.println("After clicking again, is Chrome selected? " + isSelectedAfter);
        
        WebElement safariRadio = driver.findElement(By.xpath("//input[@value='Safari']"));
        if (safariRadio.isSelected()) {
            System.out.println("Default selected browser: Safari");
        } else {
            System.out.println("No default browser selected");
        }
        
        WebElement ageGroup = driver.findElement(By.xpath("//label[text()='21-40 Years']"));
        WebElement ageInput = driver.findElement(By.xpath("//input[@value='21-40 Years']"));
        

        if (ageInput.isSelected()) {
            System.out.println("Age group (21-40 Years) is already selected.");
        } else {
            ageGroup.click();
            System.out.println("Selected Age group: 21-40 Years");
        }
        Thread.sleep(2000);
	}
}
