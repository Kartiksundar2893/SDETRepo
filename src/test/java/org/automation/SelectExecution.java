package org.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.test.SelectProperties;

public class SelectExecution extends SelectProperties{
	public static void main(String[] args) {
		BrowserLaunch();
		siteLaunch("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		
		WebElement selOptions = driver.findElement(By.xpath("//select"));
		option(selOptions);
		
		allOptions(selOptions);
		
		
	}

}
