package class2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VerifyLoginWithInvalidCredentials {

    public static void main(String[] args) {
        // Set the path to your ChromeDriver executable
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            // Open the OrangeHRM login page
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();

            // Wait for the login page to load
            Thread.sleep(3000);  // Use WebDriverWait in real projects

            // Enter invalid username and password
            driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("InvalidUser");
            driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("WrongPass");

            // Click Login button
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

            // Wait for the error message to appear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")));

            // Print the error message text
            System.out.println("Validation Message: " + errorMessage.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Optional: wait before closing
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }
}
