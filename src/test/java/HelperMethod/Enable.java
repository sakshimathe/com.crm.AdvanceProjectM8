package HelperMethod;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Enable {
	
		
		@Test(priority=1)
		public void rcb() throws InterruptedException {	
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.royalchallengers.com/");
			Thread.sleep(1000);
			driver.close();
		}
		

		@Test(priority=2 ,enabled=false)
		public void mi() throws InterruptedException {	
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.mumbaiindians.com/");
			Thread.sleep(1000);
			driver.close();
		}
		
		

		@Test(priority=0)
		public void csk() throws InterruptedException {	
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.chennaisuperkings.com/");
			Thread.sleep(1000);
			driver.close();
		}
			
			
				
				
			}


