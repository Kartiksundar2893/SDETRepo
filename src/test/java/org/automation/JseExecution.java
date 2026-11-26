package org.automation;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.test.JseScreenshot;

public class JseExecution extends JseScreenshot {
	public static void main(String[] args) throws InterruptedException, IOException {
		siteLaunch("https://www.snapdeal.com/login");
		
		WebElement user = driver.findElement(By.name("username"));
		loginFun(user,"9841723924");
		captureScreen("image");
		
		
	}

}
