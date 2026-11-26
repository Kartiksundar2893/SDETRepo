package org.test;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectProperties {
	public static WebDriver driver;
	public static Select s;
	
	
	public static void BrowserLaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	public static void siteLaunch(String urlData) {
		driver.get(urlData);
	}
	
	public static void option(WebElement sel) {
		s = new Select(sel);
		s.selectByIndex(15);
	}
	
	public static void allOptions(WebElement sel) {
		List<WebElement> allList = s.getOptions();
		
		for (WebElement item : allList) {
			String text = item.getText();
			System.out.println(text);
			
		}
		
	}
	
	

}
