package class1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class e2etest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("Webdriver.chrome.driver",
				"\"C:\\\\Users\\\\chaga\\\\OneDrive\\\\Documents\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.xpath("//span[@id='ctl00_mainContent_ddl_originStation1_CTXTaction']")).click();
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		driver.findElement(By.xpath("//a[@value='MAA']")).click();

		System.out.println(
				driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_1")).getDomAttribute("Style"));
		if (driver.findElement(By.id("Div1")).getDomAttribute("Style").contains("0.5")) {

			System.out.println("its enabled");
			Assert.assertTrue(true);

		} else {
			Assert.assertTrue(false);
		}

		Thread.sleep(2000);

		driver.findElement(By.cssSelector("input[id*=IndArm]")).click();
		driver.findElement(By.cssSelector("#divpaxinfo")).click();
		Thread.sleep(2000);
		for (int i = 1; i < 6; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();

		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(3);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		driver.findElement(By.xpath("//input[@name='ctl00$mainContent$btn_FindFlights']")).click();

	}

}
