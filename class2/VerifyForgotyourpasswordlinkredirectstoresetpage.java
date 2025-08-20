package class2;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class VerifyForgotyourpasswordlinkredirectstoresetpage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        
        try {
            // Open the OrangeHRM login page
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();

            // Wait for the page to load
            Thread.sleep(3000);

            // Locate the "Forgot your password?" link using your provided XPath
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement forgotPasswordLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")));

            // Print the text and click the link
            System.out.println("Link Text: " + forgotPasswordLink.getText());
            forgotPasswordLink.click();

            // Optional: Wait for navigation to the Reset Password page
            WebElement resetPasswordHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h6[contains(text(),'Reset Password')]")));

            // Print confirmation
            System.out.println("Navigated to: " + resetPasswordHeader.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }


	}


