package Selenium.Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
	
	@Test
	public void Example() {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String itemName="ZARA COAT 3";
		//Enter Username and Passowrd
		driver.findElement(By.id("userEmail")).sendKeys("pinky2000@gmail.com");
		driver.findElement(By.cssSelector("#userPassword")).sendKeys("Pinky@#2000");
		
		//Click on Login
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		//List all elements
		List<WebElement> list=driver.findElements(By.xpath("//div[contains(@class,'mb-3 ')]"));
		
	}

}
