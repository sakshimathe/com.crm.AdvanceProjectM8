package assignment;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.*;

import com.crm.BaseClass.baseClass;

public class AddProductToCart  extends baseClass{
	
	  @Test
	  public void searchProduct() throws InterruptedException {
		  
		  //scroll
		  WebElement ele = driver.findElement(By.linkText("$25 Virtual Gift Card"));

		  JavascriptExecutor js = (JavascriptExecutor) driver;

		  js.executeScript("arguments[0].scrollIntoView(true)", ele);
	
		  
		  // click on gift 

	     driver.findElement(By.linkText("Gift Cards")).click();
	     Thread.sleep(2000);
	     
	     
	     //click on 25 dollar gift cart
	     driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
	     Thread.sleep(2000);
	     
	     // enter recipients name
	     driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("sakshi");
	     Thread.sleep(2000);
	     
	     //enter email
	     driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("sakshimathe0@gmail.com");
	     Thread.sleep(2000);
	     
	     // enter your name
	     driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("");
	     Thread.sleep(2000);
	     
	     
	     
	     //enter email
	     driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("");
	     Thread.sleep(2000);
	     
	     
	     // enter message
	     driver.findElement(By.id("giftcard_2_Message")).sendKeys("hello demo shop");
	     Thread.sleep(2000);
	     
	     // add qty clear
	     driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
	     
	     driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
	     Thread.sleep(1000);
	     
	     //click add to   cart
	     driver.findElement(By.id("add-to-cart-button-2")).click();
	     Thread.sleep(1000);
	     
	     //click on shopping cart
	     driver.findElement(By.linkText("Shopping cart")).click();
	     
	     WebElement product = driver.findElement(By.linkText("$25 Virtual Gift Card"));

	     if(product.isDisplayed())
	     {
	     	System.out.println("Product added successfully");
	     }
	     else
	     {
	     	System.out.println("Product not added");
	     }
	     
	     
	   
	     
	    
	     
	  }
	  
	  
}

	  

