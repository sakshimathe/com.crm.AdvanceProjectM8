//package com.crm.OrangeHRM;
//
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Random;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;
//
//public class Admin {
//	@Test
//	public void main() {
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		
//		driver.findElement(By.xpath("//input[@placeholder='Username']"))
//		.sendKeys("admin");
//		
//		driver.findElement(By.xpath("//input[@placeholder='Password']"))
//		.sendKeys("admin123");
//		
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		
//		driver.findElement(By.xpath("//li[@class='oxd-main-menu-item-wrapper']")).click();
//		
//		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
//	     
//	 
//	  
//	  Actions act = new Actions(driver);
//	 
//	    driver.findElement(By.xpath("//div[text()='-- Select --']")).click();
//		 act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
//		 
//         driver.findElement(By.xpath("//div[@class='oxd-select-text-input'])[2]")).click();
//		 act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
//		 
//		 driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
//	  
//	  
//		 driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("sakshi@123");
//		
//		  Random r=new Random();
//		  int num =r.nextInt(1000);
//		  String name="sakshi"+num;
//		  System.out.println(name);
//		  
//		 WebElement username = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
//	     username.sendKeys(name);
//	     
//	     driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("admin123");
//	     
//	     driver.findElement(By.xpath("//button[@type='submit']")).click();
//	
//	}
//	
//
//}
package com.crm.OrangeHRM;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Admin {

    @Test
    public void addUser() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(3000);

        // Click Admin Menu
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        Thread.sleep(2000);

        // Click Add Button
        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

        Thread.sleep(2000);

        // User Role Dropdown
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[1]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        Thread.sleep(2000);

        // Employee Name
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"))
                .sendKeys("a");

        Thread.sleep(4000);

        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"))
                .sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

        Thread.sleep(2000);

        // Status Dropdown
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//span[text()='Enabled']")).click();

        Thread.sleep(2000);

        // Username
        Random r = new Random();
        int num = r.nextInt(1000);

        String username = "sakshi" + num;

        System.out.println("Generated Username : " + username);

        driver.findElement(By.xpath("(//input[contains(@class,'oxd-input')])[3]"))
                .sendKeys(username);

        // Password
        driver.findElement(By.xpath("(//input[@type='password'])[1]"))
                .sendKeys("Admin@123");

        // Confirm Password
        driver.findElement(By.xpath("(//input[@type='password'])[2]"))
                .sendKeys("Admin@123");

        Thread.sleep(2000);

        // Save
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(5000);

        System.out.println("User Added Successfully");

        driver.quit();
    }
}