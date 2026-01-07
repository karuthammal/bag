package test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Handle {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("");
		Thread.sleep(2000);
		driver.findElement(By.id("")).click();
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
		Thread.sleep(2000);
		alert.accept();
		Thread.sleep(2000);
		driver.findElement(By.id("")).click();
		Alert alert9 = driver.switchTo().alert();
		String text5 = alert9.getText();
		System.out.println(text5);
		Thread.sleep(2000);
		alert.dismiss();
		Thread.sleep(2000);
		driver.findElement(By.id("")).click();
		Alert alert5 = driver.switchTo().alert();
		alert5.sendKeys("Karuthammal");
		Thread.sleep(2000);
		alert5.accept();
		
				
		

	}

}
