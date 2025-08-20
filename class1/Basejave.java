package class1;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Basejave {

    public static void main(String[] args) throws InterruptedException {
        
    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


    	String[] itemsNeeded = {"Brocolli", "Carrot", "Tomato", "Cucumber"};

    	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
    	Thread.sleep(3000); // Wait for page load
    	addItems(driver, itemsNeeded);
    	driver.findElement(By.xpath("//img[@alt='Cart']")).click();
    	driver.findElement(By.cssSelector("div[class='cart-preview active'] button[type='button']")).click();
    	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
    	driver.findElement(By.className("promoCode")).sendKeys("Soubhagya");
    	driver.findElement(By.cssSelector(".promoBtn")).click();
    	System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
    	
    

    	base b=new base();
    	b.addItems(driver, itemsNeeded);

       
    
        
    }

    public static void addItems(WebDriver driver, String[] itemsNeeded) {
        List<WebElement> products = driver.findElements(By.cssSelector(".product"));

        List<String> itemsNeedList = Arrays.asList(itemsNeeded);
        int j = 0;

        for (int i = 0; i < products.size(); i++) {
            String[] name = products.get(i).findElement(By.cssSelector(".product-name")).getText().split("-");
            String formattedName = name[0].trim();

            if (itemsNeedList.contains(formattedName)) {
                j++;
                products.get(i).findElement(By.cssSelector(".product-action")).click();
                System.out.println("Added to cart: " + formattedName);

                if (j == itemsNeeded.length) {
                    break;
                }
            }
        }
    }
    }
