package Functional;
import org.testng.Reporter;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.Test;

public class Admin {
	public static WebDriver driver=null;
	@Parameters({"browser","url"})
//	@Parameters("url")

	@Test(priority=0,groups = "smoke")
	public void  tc_001( String browser ,String url) {
		
		
	Reporter.log("I am tc_001",true);
	
           // String browser="FRIEFOX";

//		   if(browser.equalsIgnoreCase("chrome")) {
//		   driver=new ChromeDriver();
//		 
//	 }
//	       else if(browser.equalsIgnoreCase("firefox")) {
//	       driver=new FirefoxDriver();
//	 
//	}
//	    
//	       else if(browser.equalsIgnoreCase("edge")) {
//	        driver=new EdgeDriver();
//	     
//	    }
//	    
//	    else {
//	    	 driver =new ChromeDriver();
//	}
//		   driver.manage().window().maximize();
//		   driver.get("https://demowebshop.tricentis.com/");
		 
		 
	
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	driver.close();
	//Assert.fail();
	
	}
	
	//public static WebDriver driver=null;
	@Parameters({"browser","url"})
   //@Parameters("url")
	@Test(priority=1,groups = "smoke")
	public void  tc_002(String browser ,String url) {
		
		Reporter.log("I am tc_002",true);
		
		//System.out.println("I am tc_002");
	
  //  String browser="chrome";

//	   if(browser.equalsIgnoreCase("chrome")) {
//	   driver=new ChromeDriver();
//	 
//}
//    else if(browser.equalsIgnoreCase("firefox")) {
//    driver=new FirefoxDriver();
//
//}
// 
//    else if(browser.equalsIgnoreCase("edge")) {
//     driver=new EdgeDriver();
//  
// }
// 
// else {
// 	 driver =new ChromeDriver();
//}
	   driver.manage().window().maximize();
	   driver.get("https://demowebshop.tricentis.com/");
	 
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	driver.close();
	//Assert.fail();
}
}
