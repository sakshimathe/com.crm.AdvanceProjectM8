package Assertion;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertMethods {
	
	@Test
	public void main() {
		String expected_url = "https://demowebshop.tricentis.com/";
		WebDriver driver =new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		 String actual_url = driver.getCurrentUrl();
		 assertEquals(actual_url, expected_url,"I am not in DWS");
		 driver.close();
		
	}

}
