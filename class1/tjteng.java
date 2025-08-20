package class1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tjteng {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\chaga\\OneDrive\\Documents\\chromedriver-win64\\chromedriver.exe");
	        
	        WebDriver driver = new ChromeDriver();
	        
	        driver.get("https://tjteng.co.kr/en");
	        driver.findElement(By.xpath("//p[contains(text(), '베어링 외륜의 코킹 부위를 정밀하게 측정하는 전용 게이지')]\r\n"
	        		+ "")).click();

	}

}
