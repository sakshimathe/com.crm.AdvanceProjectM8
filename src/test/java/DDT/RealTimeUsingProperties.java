package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Driver;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import FileUtility.ReadFromProperties;

public class RealTimeUsingProperties {
	
	public static WebDriver driver=null;
	
	@Test
	public void main() throws IOException, InterruptedException
	{
	  
		String browser=ReadFromProperties.singleData("browser");
		String url=ReadFromProperties.singleData("url");
		String username=ReadFromProperties.singleData("username");
		String password=ReadFromProperties.singleData("password");
		
		
		
		
//	   WebDriver driver=null;
//		Properties prop= new Properties();
//		FileInputStream fis = new FileInputStream("./src/test/resources/Configuration.properties");
//		prop.load(fis);
//		String browser=prop.getProperty("browser");
//		String url=prop.getProperty("url");
//		String username=prop.getProperty("username");
//		String password=prop.getProperty("password");
		
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new ChromeDriver();
		}
		
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		 Thread.sleep(2000);
		
		 driver.get(url);
		 Thread.sleep(2000);
		driver.findElement(By.className("ico-login")).click();
		
		 //enter email
	     driver.findElement(By.id("Email")).sendKeys(username);
	     
	 
	     
	   //enter password
	     driver .findElement(By.id("Password")).sendKeys(password);
	    
	     
	     driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
		
	}


