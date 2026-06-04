package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertMethods {
	
public static WebDriver driver=null;
public static SoftAssert soft=null;
	
	@BeforeMethod
	
	public void pre() {
		soft=new SoftAssert();
		soft.assertNull(driver,"driver doest not contains null");
		driver =new ChromeDriver();
		soft.assertNotNull(driver,"driver doest contains null");
		 driver.manage().window().maximize();
		 driver.get("https://demowebshop.tricentis.com/");
		 System.out.println("before method");
		
		
	}

	@Test
	public void main() {
		String expected_url = "https://demowebshop.tricentis.com/";

		 String actual_url = driver.getCurrentUrl();
		 soft.assertEquals(actual_url, expected_url,"I am not in DWS");
		 driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys("sakshimathe0@gmail.com");
		 driver.findElement(By.id("Password")).sendKeys("dimple123");
		 driver.findElement(By.cssSelector(".button-1.login-button")).click();
		 String actual_url2 = driver.getCurrentUrl();
		 
		soft.assertEquals(actual_url, expected_url,"defect is found login is successful");
        WebElement forgotPassword = driver.findElement(By.className("forgot-password"));
        soft.assertTrue(forgotPassword.isDisplayed(),"password element is not displayed");
        WebElement email = driver.findElement(By.id("Email"));
        String textValue=email.getAttribute("value");
        soft.assertFalse(("".equals(textValue)));
	}	 
	
	@AfterMethod
		 public void post()
	     {	 
		 driver.close();
		 System.out.println("After method");
		 }
        
		
	

}




