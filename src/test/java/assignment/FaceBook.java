package assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class FaceBook extends baseClass {
  
    		@Test
    		
    	public void facebook() throws InterruptedException {

    			// Open Facebook
    			driver.get("https://www.facebook.com/");

    		

    			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


    			WebElement createAcc = wait.until(
    					ExpectedConditions.elementToBeClickable(
    							By.linkText("Create new account")));

    			createAcc.click();

    			// Enter first name
    			WebElement firstName = wait.until(
    					ExpectedConditions.visibilityOfElementLocated(
    							By.xpath("//input[contains(@type,'text')]")));

    			firstName.sendKeys("Sakshi");

    			// Verify entered text
    			String actualValue = firstName.getAttribute("value");

    			if (actualValue.equals("Sakshi")) {
    				System.out.println("First name entered successfully");
    			} else {
    				System.out.println("First name not entered");
    			}

    		
    		}
    	}