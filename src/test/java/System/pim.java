package System;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class pim {
	
	@Test(priority=0,groups = "end")
	public void  tc_009() {
	System.out.println("I am tc_009");
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://x.com/");
	driver.close();

}
	
	@Test(priority=1,groups = "end")
	public void  tc_0010() {
	System.out.println("I am tc_0010");
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.oracle.com/");
	driver.close();
	
	}}
