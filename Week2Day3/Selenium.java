package Week2Day3;

import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver(); //Object method and assigning the class
		driver.get("http://www.facebook.com/");//Get method
		driver.manage().window().maximize();//Maximize the window
		driver.close();//directly it will manage to close the window
		}
}
