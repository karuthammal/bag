package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Loginpage {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		Thread.sleep(2000);
		WebElement username = driver.findElement(By.name(""));
		username.sendKeys("Admin");
		
		WebElement password = driver.findElement(By.name(""));
		password.sendKeys("admin123");
		
		WebElement button = driver.findElement(By.xpath(""));
		button.click();
		
		

	}

}
