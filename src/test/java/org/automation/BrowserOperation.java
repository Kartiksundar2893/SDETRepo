package org.automation;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.test.MainProgram;

public class BrowserOperation extends MainProgram {
	public static void main(String[] args) throws InterruptedException, AWTException {
		BrowserLaunch();
		UrlGet("https://www.amazon.in/");
		callTitle();
		callCurrentUrl();
		WebElement searchText = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		valuePass(searchText, "Watches");
		
		WebElement searchBox = driver.findElement(By.id("nav-search-submit-button"));
		clickSearch(searchBox);
		
		scrollDown();
		
		scrollUp();
		
		WebElement dClick = driver.findElement(By.id("twotabsearchtextbox"));
		reSearch(dClick, "Laptop");
	}

}
