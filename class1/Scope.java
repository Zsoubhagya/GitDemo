package class1;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;

public class Scope {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Locate the footer section
        WebElement footer = driver.findElement(By.id("gf-BIG"));

        // Find all links in the footer
        List<WebElement> links = footer.findElements(By.tagName("a"));
        System.out.println("Total links in footer: " + links.size());

        // Loop through each link and open in new tab
        for (int i = 0; i < links.size(); i++) {
            links = footer.findElements(By.tagName("a")); // refresh list to avoid stale element
            String clickOnLinkTab = Keys.chord(Keys.CONTROL, Keys.ENTER);
            links.get(i).sendKeys(clickOnLinkTab);
            Thread.sleep(2000); // wait for tab to open
        }

        // Switch to each tab and print title
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            driver.switchTo().window(window);
            System.out.println("Page Title: " + driver.getTitle());
        }

        driver.quit();
    }
}
