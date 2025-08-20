package class2;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VerifyLoginMandatoryField {

    public static void main(String[] args) {

        // Set the path to your ChromeDriver executable
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            // Open the login page
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();

            // Wait for the page to load (not best practice, but acceptable for quick demo)
            Thread.sleep(3000);

            // Click the Login button without entering credentials
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

            // Wait for the "Required" validation message to appear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement requiredMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@class='orangehrm-login-slot-wrapper']//div[1]//div[1]//span[1]")));

            // Print the validation message
            System.out.println("Validation Message: " + requiredMessage.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Optional: wait before closing
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }
}
