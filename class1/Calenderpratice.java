package class1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Calenderpratice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String monthNumber = "7";
		String Date = "12";
		String Year = "2025";
		String[] expectedlist = {monthNumber,Date,Year};
		WebDriver driver = new ChromeDriver();
				driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
				driver.findElement(By.cssSelector(".react-date-picker__wrapper")).click();
				driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
				driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
				driver.findElement(By.xpath("//button[text()='"+Year+"']")).click();
				List<WebElement> months = driver.findElements(By.xpath("//button[contains(@class,'react-calendar__year-view__months__month')]"));
				months.get(Integer.parseInt(monthNumber)-1).click();
				driver.findElement(By.xpath("//abbr[text()='"+Date+"']")).click();
				
				System.out.println(driver.findElement(By.cssSelector(".react-date-picker")).getText());
				List<WebElement> actualList = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
				
				for (int i = 0; i < actualList.size(); i++) {
				    System.out.println(actualList.get(i).getAttribute("value"));
				    Assert.assertEquals(actualList.get(i).getAttribute("value"), expectedlist[i]);
				}
		

	}

}
