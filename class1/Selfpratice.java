package class1;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selfpratice {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
            "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        List<WebElement> radioButtons = driver.findElements(By.cssSelector("input[name='radioButton']"));
        for (WebElement radio : radioButtons) {
            radio.click();
            Thread.sleep(2000);
        }

        driver.findElement(By.cssSelector("#autocomplete")).sendKeys("Xyg");

        WebElement staticDropdown = driver.findElement(By.cssSelector("#dropdown-class-example"));
        Select dropdown = new Select(staticDropdown);
        dropdown.selectByIndex(3);
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByVisibleText("Option2");
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByValue("option1");
        System.out.println(dropdown.getFirstSelectedOption().getText());

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (WebElement checkbox : checkboxes) {
            if (!checkbox.isSelected()) {
                checkbox.click();

                // Click on 'Open Window' button
                driver.findElement(By.cssSelector("#openwindow")).click();

                // Store the current (parent) window
                String originalWindow = driver.getWindowHandle();

                // Get all window handles
                Set<String> allWindows = driver.getWindowHandles();

                // Loop to switch to the new window
                for (String window : allWindows) {
                    if (!window.equals(originalWindow)) {
                        driver.switchTo().window(window); // switch to new window
                        break;
                    }
                }

                // Close the new window and return to the original
                driver.close();
                driver.switchTo().window(originalWindow);
            }
        }

        // Optional: Quit driver
        driver.quit();
    }
}
