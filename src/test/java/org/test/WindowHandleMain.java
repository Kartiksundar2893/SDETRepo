package org.test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandleMain {
	public static WebDriver driver;
	public static Robot r;
	public static Actions a;
	public static WebDriverWait w;
	public static FluentWait<WebDriver> fw;
	
	public static void siteLaunch(String urlData) {
		driver = new ChromeDriver();
		driver.get(urlData);
	}
	
	public static void maxSize() {
		driver.manage().window().maximize();
	}
	
	public static void impWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	public static void searchText(WebElement s, String text) {
		s.sendKeys(text);
	}
	public static void searchButton() throws AWTException, InterruptedException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER); r.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
	}
	
	public static void expWait(WebElement e) {
		w = new WebDriverWait(driver,Duration.ofSeconds(2));
		w.until(ExpectedConditions.visibilityOf(e));
	}
		
	public static void prodClick(WebElement e) {
		a = new Actions(driver);
		a.click(e).perform();
	}
	
	public static void switchWindow(String s1, Set<String>s2) throws InterruptedException {
		for (String childId : s2) {
			if(!childId.equals(s1)) {
				driver.switchTo().window(childId);
				Thread.sleep(1000);
			}
			
		}
	}
	
	public static void fluWait() {
		fw = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(2))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
	}
	
	public static void proClick(WebElement p) {
		a.click(p).perform();
	}
}
