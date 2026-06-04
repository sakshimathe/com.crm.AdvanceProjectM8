package DWSTestCase;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class GiftCartAndFacebook extends baseClass {
	@Test(priority = 0) 
	public void giftCart() throws Exception {
		driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("sakshi");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("sakshimathe0@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Hello");
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		Thread.sleep(2000);

		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		Thread.sleep(2000);

		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(2000);
		
		WebElement product = driver.findElement(By.linkText("$25 Virtual Gift Card"));

	        if (product.isDisplayed()) {
	            System.out.println("Product added successfully And Testcase is pass");
	        } else {
	            driver.quit();
	            throw new Exception("Product not added and Testcase is fail");
	        }
	}
	
	@Test(priority = 1)   
    public void facebook() throws InterruptedException {

        WebElement facebookLink = driver.findElement(
                By.xpath("//a[text()='Facebook']"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);",facebookLink);
        
        List<WebElement> links = driver.findElements(
                By.xpath("//div[@class='column follow-us']//ul/li/a"));

        for (WebElement web : links) {
            String url = web.getAttribute("href");
            js.executeScript("window.open(arguments[0], '_blank');",url);
            Thread.sleep(2000);
        }

        String parentPage = driver.getWindowHandle();
        
        Set<String> childs = driver.getWindowHandles();
        for (String str : childs) 
        {
            driver.switchTo().window(str);
            String actual_url = driver.getCurrentUrl();
            if (actual_url.contains("facebook.com"))
            {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement createAccount = wait.until(
                        ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'Create new account')]")));
                createAccount.click();
                Thread.sleep(3000);
                WebElement firstName = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//input[contains(@type,'text')])[1]")));
                firstName.sendKeys("Sakshi");
                Thread.sleep(3000);
                String value = firstName.getAttribute("value");
                System.out.println(value);
                if (value.equals("Sakshi"))
                {
                    System.out.println("First Name entered successfully");
                } 
                
                else 
                {
                    System.out.println("First Name not entered");
                }
                driver.close(); 
                driver.switchTo().window(parentPage);
                break;
            }
        }
        driver.switchTo().window(parentPage);
	}

}