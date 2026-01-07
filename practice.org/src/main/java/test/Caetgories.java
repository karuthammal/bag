package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Caetgories {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement j = driver.findElement(By.id("searchDropdownBox"));
		j.click();
		Thread.sleep(2000);
		Select k = new Select(j);
		k.selectByIndex(2);
		j.click();
		Thread.sleep(2000);
		j.submit();
		
	}

}
