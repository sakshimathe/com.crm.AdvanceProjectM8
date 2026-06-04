package Functional;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login {
	
	@Test(priority=0,groups = "system")
	public void  tc_005() {
	System.out.println("I am tc_005");
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.bata.com/in/");
	driver.close();
	fail();

}
	
	@Test(priority=1,groups = "system")
	public void  tc_006() {
	System.out.println("I am tc_006");
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.myntra.com/shoes");
	driver.close();
     fail();
	
	}
}
