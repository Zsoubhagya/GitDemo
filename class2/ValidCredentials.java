package class2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidCredentials {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Set the path to your ChromeDriver executable
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		try {
			// Open the OrangeHRM login page
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

			// Maximize the window
			driver.manage().window().maximize();

			// Wait for page to load (a better way is to use WebDriverWait)
			Thread.sleep(3000); // For demo purposes only

			// Locate username input and send "Admin"
			WebElement usernameInput = driver.findElement(By.cssSelector("input[placeholder='Username']"));
			usernameInput.sendKeys("Admin");

			// Locate password input and send "admin123" (this is the demo password)
			WebElement passwordInput = driver.findElement(By.cssSelector("input[placeholder='Password']"));
			passwordInput.sendKeys("admin123");

			// Locate and click the login button
			WebElement loginButton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
			loginButton.click();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Optionally close the browser after a few seconds
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			driver.quit();
		}
	}
}