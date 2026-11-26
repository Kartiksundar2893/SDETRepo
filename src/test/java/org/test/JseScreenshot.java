package org.test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JseScreenshot {
	public static WebDriver driver;
	public static JavascriptExecutor js;
	public static TakesScreenshot ts;

	public static void siteLaunch(String urlData) throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(urlData);
		Thread.sleep(3000);
	}
	
	public static void loginFun(WebElement ele, String data) {
		js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','"+data+"')", ele);
	}
	
	public static void captureScreen(String fileName) throws IOException {
		ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File des = new File("C:\\Users\\skska\\eclipse-workspace\\ProjectMavenFolderApril26\\Screenshot\\"+fileName+".png");
		FileUtils.copyFile(src, des);
		
	}

}
