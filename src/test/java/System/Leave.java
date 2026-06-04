package System;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Leave {

	
	@Test(priority=0,groups = "functional")
	public void  tc_007() {
	System.out.println("I am tc_007");
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.tripadvisor.in/");
	driver.close();
	
	
	}
	@Test(priority=1,groups = "functional")
	public void  tc_008() {
	System.out.println("I am tc_008");
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.yatra.com/");
	driver.close();
}
}
