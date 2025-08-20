package class1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Locatorsclass1 {


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");
	    WebDriver driver = new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    driver.get("https://rahulshettyacademy.com/locatorspractice/");
	    driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("Soubhagya");
	    driver.findElement(By.name("inputPassword")).sendKeys("Qwerty@gmail.com");
	    driver.findElement(By.cssSelector(".submit")).click();
	    System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
	    driver.findElement(By.linkText("Forgot your password?")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//form/input[1]")).sendKeys("Soubhagya");
	    driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("testingu914@gmail.com");
	    driver.findElement(By.xpath("//form/input[3]")).sendKeys("5655437897");
	    driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
	    driver.findElement(By.cssSelector("p.infoMsg")).getText();
	    driver.findElement(By.xpath("//button[@class='go-to-login-btn']")).click();
	    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("rahul");
	    driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("rahulshettyacademy");
	    WebElement checkbox = driver.findElement(By.id("chkboxOne"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
	    WebElement signInBtn = driver.findElement(By.cssSelector("button.submit.signInBtn"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInBtn);
	   


	    
	    
	}

}
