package org.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.test.AlertsMain;

public class AlertExecution extends AlertsMain {
	public static void main(String[] args) throws InterruptedException {
		siteLaunch("https://www.way2automation.com/way2auto_jquery/alert.php#load_box");
		toWait();
		
		WebElement inputClick = driver.findElement(By.xpath("//a[contains(text(),'Input Alert')]"));
		toClick(inputClick);
		
		toSwitch(1);
		
		WebElement alertClick = driver.findElement(By.xpath("//button[contains(text(),'to demonstrate the Input box.')]"));		
		toAlert(alertClick);
		objAlert();
		
		
	}

}
