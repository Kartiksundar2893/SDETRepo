package org.test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;

public class MainProgram {
	public static WebDriver driver;
	public static Robot r;
	public static Actions a;
	public static JavascriptExecutor js;
	
	public static void BrowserLaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	public static void UrlGet(String urlData) throws InterruptedException {
		driver.get(urlData);
		Thread.sleep(3000);
	}
	
	public static void callTitle() {
		String title = driver.getTitle();
		System.out.println("Page Title :"+title);
	}
	
	public static void callCurrentUrl() {
		String siteUrl = driver.getCurrentUrl();
		System.out.println("Page Url :"+siteUrl);
	}
	
	public static void valuePass(WebElement ele, String value) {
		ele.sendKeys(value);
	}
	
	public static void clickSearch(WebElement cl) {
		cl.click();
	}
	
	public static void scrollDown() throws AWTException, InterruptedException {
		Thread.sleep(1000);
		r = new Robot();
		r.keyPress(KeyEvent.VK_PAGE_DOWN); r.keyRelease(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_PAGE_DOWN); r.keyRelease(KeyEvent.VK_PAGE_DOWN);
	}
	
	public static void scrollUp() {
		a = new Actions(driver);
		a.keyDown(Keys.PAGE_UP).keyUp(Keys.PAGE_UP).keyDown(Keys.PAGE_UP).keyUp(Keys.PAGE_UP).build().perform();
	}
	
	public static void reSearch(WebElement re, String data) {
		a.doubleClick(re)
		.sendKeys(data)
		.keyDown(Keys.ENTER).keyUp(Keys.ENTER).build()
		.perform();

	}
	
/*	public static void sendText(String data, WebElement t) {
		js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','"+data+"')", t);	
	} */
	
}

