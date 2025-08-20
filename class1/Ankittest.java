package class1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ankittest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver",
	            "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        
	        driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
	        driver.findElement(By.cssSelector("#txtUsername")).sendKeys("Admin");
	        driver.findElement(By.id("txtPassword")).sendKeys("Qedge123!@#");
	        driver.findElement(By.xpath("//input[@class='button']")).click();
	        driver.findElement(By.xpath("(//a[@class='firstLevelMenu']) [1]")).click();
	        driver.findElement(By.cssSelector("#searchSystemUser_userName")).sendKeys("blessy");
	        WebElement staticDropdown = driver.findElement(By.cssSelector("#searchSystemUser_userType"));
	        Select dropdown = new Select(staticDropdown);
	        dropdown.selectByIndex(1);
	        System.out.println(dropdown.getFirstSelectedOption().getText());
	        dropdown.selectByVisibleText("ESS");
	        System.out.println(dropdown.getFirstSelectedOption().getText());
	        Thread.sleep(2000);
	        driver.findElement(By.cssSelector("#searchSystemUser_employeeName_empName")).sendKeys("blessy B");
	        WebElement staticDropdown1 = driver.findElement(By.cssSelector("#searchSystemUser_status"));
	        Select dropdown1 = new Select(staticDropdown1);
	        dropdown1.selectByVisibleText("Enabled");
	        System.out.println(dropdown.getFirstSelectedOption().getText());
	        dropdown1.selectByIndex(1);
	        System.out.println(dropdown.getFirstSelectedOption().getText());
	        driver.findElement(By.cssSelector(".searchbutton")).click();
	        		
	       
	        
	    

	}

}
