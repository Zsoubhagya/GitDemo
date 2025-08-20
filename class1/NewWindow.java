package class1;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.WINDOW);
		Set<String> Handels = driver.getWindowHandles();
		Iterator<String> it = Handels.iterator();
		String parentWindowId = it.next();
		String childWindowId = it.next();
		driver.switchTo().window(childWindowId);
		driver.get("https://rahulshettyacademy.com/");

		// Switch to the correct tab/window if needed
		String courseName = driver
		        .findElements(By.xpath("//h2/a[contains(text(), 'All-Access Membership-Complete Access')]"))
		        .get(0)  // Get the first matching element from the list
		        .getText();  // Then get its text

		driver.switchTo().window(parentWindowId);

		// Use the captured course name in an input field
		WebElement name = driver.findElement(By.cssSelector("input[name='name']"));
				name.sendKeys(courseName);
				File file =name.getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(file, new File("logo.png"));
				
				System.out.println(name.getRect().getDimension().getHeight());
				System.out.println(name.getRect().getDimension().getWidth());
				

	}

}
