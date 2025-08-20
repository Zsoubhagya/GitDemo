package class1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("Webdriver.chrome.driver",
				"\"C:\\\\Users\\\\chaga\\\\OneDrive\\\\Documents\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		driver.findElement(By.xpath("//span[@id='ctl00_mainContent_ddl_originStation1_CTXTaction']")).click();
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		Thread.sleep(2000);
		// driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']"))
				.click();
		System.out.println(driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_1")).getDomAttribute("Style"));

		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
		System.out.println(driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_1")).getDomAttribute("Style"));
		if(driver.findElement(By.id("Div1")).getDomAttribute("Style").contains("0.5"))
		{
			
			
			System.out.println("its enabled");
			    Assert.assertTrue(true);
			    
			
		}
		 else
		{
			Assert.assertTrue(false);
		}
	}

}
