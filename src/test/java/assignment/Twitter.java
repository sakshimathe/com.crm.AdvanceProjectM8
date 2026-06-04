package assignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class Twitter extends baseClass {

	@Test
	public void twitter() throws InterruptedException {

		// Scroll to Facebook link
		WebElement facebook = driver.findElement(
				By.xpath("//a[text()='Facebook']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", facebook);

		// Find all social media links
		List<WebElement> links = driver.findElements(
				By.xpath("//div[@class='column follow-us']//ul/li/a"));

		// Open all links in new tab
		for (WebElement web : links) {

			String url = web.getAttribute("href");

			js.executeScript("window.open(arguments[0], '_blank');", url);

			Thread.sleep(2000);
		}

		// Switch to Twitter(X) window
		Set<String> allwindows = driver.getWindowHandles();

		for (String window : allwindows) {

			driver.switchTo().window(window);

			String currentUrl = driver.getCurrentUrl();

			if (currentUrl.contains("x.com")) {

				break;
			}
		}

		// Click Create account button
		WebElement createAccount = driver.findElement(
				By.linkText("Create account"));

		if (createAccount.isEnabled()) {

			System.out.println("Create account button is enabled");

			createAccount.click();

		} else {

			System.out.println("Create account button is disabled");
		}

		Thread.sleep(3000);

		// Fill Name
		driver.findElement(By.name("name"))
				.sendKeys("Sakshi");

		// Fill Email
		driver.findElement(By.name("email"))
				.sendKeys("sakshimathe20@gmail.com");

		// Select Month
		driver.findElement(By.id("SELECTOR_1")).click();

		driver.findElement(By.xpath("//span[text()='May']"))
				.click();

		// Select Day
		driver.findElement(By.id("SELECTOR_2")).click();

		driver.findElement(By.xpath("//span[text()='10']"))
				.click();

		// Select Year
		driver.findElement(By.id("SELECTOR_3")).click();

		driver.findElement(By.xpath("//span[text()='2002']"))
				.click();

		driver.findElement(By.xpath("//button[@type='button']")).click();
	}
}