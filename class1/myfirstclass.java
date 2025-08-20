package class1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class myfirstclass {
	
	public static void main(String[] args) {
		
		//Invoking Browser
		//Chrome - ChromeDriver ->Methods close get
		//Firefox- FirefoxDriver ->methods close get
		//WebDriver close get
		//WebDriver methods + class methods
		//ChromeDriver.exe -> Chrome browser
		//step to is invoke to driver //
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");
		//WebDriver driver = new ChromeDriver();
		
		
		//Firefox Launch
		//geckodriver
		
		//webdriver.gecko.driver
		//System.setProperty("webdriver.gecko.driver", "C:\\Users\\chaga\\Downloads\\geckodriver-v0.36.0-win64\\geckodriver.exe");

		//WebDriver driver = new FirefoxDriver();
		//driver.get("https://rahulshettyacademy.com/");
		//System.out.println(driver.getTitle());
		//System.out.println(driver.getCurrentUrl());
		//driver.close();
		//driver.quit();
		
		//Microsoft Edge Launch
		//webdriver.Edge.driver
		System.setProperty("webdriver.edge.driver", "C:\\Users\\chaga\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/");
				System.out.println(driver.getTitle());
				System.out.println(driver.getCurrentUrl());
				driver.close();
	
	}
}
