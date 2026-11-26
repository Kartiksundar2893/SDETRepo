package org.automation;

import java.awt.AWTException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.test.WindowHandleMain;

public class WindowHandleAuto extends WindowHandleMain {
	public static void main(String[] args) throws AWTException, InterruptedException {
		siteLaunch("https://www.amazon.in/");
		maxSize();
		impWait();
		
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		searchText(search,"moto g57");
		searchButton();
		
		WebElement clickElement = driver.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-2 puis-line-clamp-3-for-col-4-and-8 s-link-style a-text-normal'])[3]"));
		expWait(clickElement);
		prodClick(clickElement);
		
		String parentId = driver.getWindowHandle();
		Set<String> allId = driver.getWindowHandles();
		
		switchWindow(parentId, allId);
		
		fluWait();
		
		WebElement imgClick = driver.findElement(By.xpath("//div[@id='main-image-container']"));
		proClick(imgClick);
		
		

		
		
	}

}
