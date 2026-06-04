package assignment;
import java.io.File;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class youtube extends baseClass{

	@Test
	public void socialMedia() throws InterruptedException, IOException {
		

		driver.get("https://www.youtube.com/user/nopCommerce");

		// Take screenshot
		int count = 1;
		TakesScreenshot ts = (TakesScreenshot) driver;

		File source = ts.getScreenshotAs(OutputType.FILE);

		File destination = new File("./screenshot/youtube"+ count + ".png");

		FileUtils.copyFile(source, destination);

		System.out.println("YouTube screenshot taken successfully");
		// Check search field displayed or not
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement search = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//input[@name='search_query']")));

		System.out.println("Search Field Displayed : "
				+ search.isDisplayed());

		search.sendKeys("Selenium tutorial");

		driver.findElement(By.xpath("//button[@title='Search']"))
				.click();
		
		

		

		
			
	

		
	}
}
