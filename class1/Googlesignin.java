package class1;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Googlesignin {

    public static void main(String[] args) {

        // Set path to your ChromeDriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

        // Set ChromeOptions to disable Google sign-in popup and other interruptions
        ChromeOptions options = new ChromeOptions();

        // Set preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("credentials_enable_service", false);  // Disable password manager
        prefs.put("profile.password_manager_enabled", false);

        // Apply preferences and arguments
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");

        // Initialize WebDriver with options
        WebDriver driver = new ChromeDriver(options);

        // Open target website (choose one)
        // driver.get("https://www.google.com");
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // You can continue with further interactions here...

    }
}
