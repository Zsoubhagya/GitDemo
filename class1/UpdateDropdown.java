package class1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class UpdateDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		System.setProperty("Webdriver.chrome.driver", "\"C:\\\\Users\\\\chaga\\\\OneDrive\\\\Documents\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Assert.assertFalse((driver.findElement(By.cssSelector("input[id*=IndArm]")).isSelected()));
		System.out.println(driver.findElement(By.cssSelector("input[id*=IndArm]")).isSelected());
		driver.findElement(By.cssSelector("input[id*=IndArm]")).click();
		Assert.assertTrue((driver.findElement(By.cssSelector("input[id*=IndArm]")).isSelected()));
		System.out.println(driver.findElement(By.cssSelector("input[id*=IndArm]")).isSelected());
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		Thread.sleep(2000);
		
		
		driver.findElement(By.cssSelector("#divpaxinfo")).click();
		Thread.sleep(2000);
		
		//int i=1;
	//while (i<7)	
//	{
//		driver.findElement(By.id("hrefIncAdt")).click();
	//	i++;
		
	//}	
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		for (int i=1;i<6;i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
			
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "6 Adult");
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

	}

}
