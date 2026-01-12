package com.qa.opencart.Factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.errors.AppError;
import com.qa.opencart.exceptions.BrowserException;
import com.qa.opencart.exceptions.FrameworkException;

public class DriverFactory {

	public static WebDriver driver;
	Properties prop;
	
	public WebDriver initDriver(Properties prop) {
		String browserName=prop.getProperty("browser");
		
		System.out.println("browser name is :"+ browserName);
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;

		default:
			System.out.println("plz pass the right browser name..."+browserName);
			throw new BrowserException(AppError.BROWSER_NOT_FOUND);
			
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get(prop.getProperty("url"));
		
		return driver;
	}
	
	
	public Properties initProp() {
		prop=new Properties();
		FileInputStream ip=null;
		
		String envName=System.getProperty("prod");
		System.out.println("running test suit on env-->"+envName);
	
		if(envName==null) {
			System.out.println("env name is null, hence running it on QA environment...");
			try {
				ip=new FileInputStream(AppConstants.CONFIG_QA_FILE_PATH);
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		}
		else {
		try {
		switch (envName.trim().toLowerCase()) {
		case "qa":
			ip=new FileInputStream(AppConstants.CONFIG_QA_FILE_PATH);
			break;
		case "stage":
			ip=new FileInputStream(AppConstants.CONFIG_STAGE_FILE_PATH);
			break;
		case "dev":
			ip=new FileInputStream(AppConstants.CONFIG_DEV_FILE_PATH);
			break;
		case "uat":
			ip=new FileInputStream(AppConstants.CONFIG_UAT_FILE_PATH);
			break;
		case "prod":
			ip=new FileInputStream(AppConstants.CONFIG_FILE_PATH);
			break;

		default:
			System.out.println("please pass right env name.."+envName);
			throw new FrameworkException("WRONG ENV PASSED");
		}
		}
		 catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		}
		
		try {	
			prop.load(ip);
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}
	
	public static String getScreenshot(String methodName) {
		File srcfile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String path=System.getProperty("user.dir")+"/screenshot/"+methodName+"_"+System.currentTimeMillis()+".png";
		
		File destination=new File(path);
		try {
			FileHandler.copy(srcfile, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return path;
	}
	
}
