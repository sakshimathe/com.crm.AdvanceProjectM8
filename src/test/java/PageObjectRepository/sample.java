package PageObjectRepository;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Com.crm.POM.HomePage;
import FileUtility.ReadFromProperties;

public class sample {
	public static WebDriver driver=null;
	
	@Test
	public void main() throws IOException, InterruptedException
	{
	  
		String browser=ReadFromProperties.singleData("browser");
		String url=ReadFromProperties.singleData("url");
		String username=ReadFromProperties.singleData("username");
		String password=ReadFromProperties.singleData("password");
		
		
		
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
		 
	HomePage home=new HomePage(driver);
	home.getloginLink().click();
	home.getEmail().sendKeys(username);
	home.getpassword().sendKeys(password);
	home.getloginbutton().click();
	home.getBooks().click();
	
	
		
		
		
		 
	}
	}


