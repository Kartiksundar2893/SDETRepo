package org.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsMain {
	public static WebDriver driver;
	public static Alert d;
	
	public static void siteLaunch(String urlData) {
		driver = new ChromeDriver();
		driver.get(urlData);
		driver.manage().window().maximize();
	}
	
	public static void toWait() throws InterruptedException {
		Thread.sleep(3000);
	}
	
	public static void toClick(WebElement e) {
		e.click();
	}
	
	public static void toSwitch(int a) throws InterruptedException {
		driver.switchTo().frame(a);
		Thread.sleep(2000);
		
	}
	
	public static void toAlert(WebElement al) {
		al.click();
	}
	public static void objAlert() {
		d = driver.switchTo().alert();
		d.sendKeys("Karthik");
		d.accept();
	}
	

}
