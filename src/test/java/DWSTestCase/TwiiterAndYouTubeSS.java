package DWSTestCase;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class TwiiterAndYouTubeSS extends baseClass {


	@Test(priority = 0, groups = "twitterYtScreenshot")
    public void twitter() {
        WebElement facebookLink =
                driver.findElement(By.xpath("//a[text()='Facebook']"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", facebookLink);

        List<WebElement> links = driver.findElements(
                By.xpath("//div[@class='column follow-us']//ul/li/a"));
        for (WebElement web : links) {
            String url = web.getAttribute("href");
            js.executeScript("window.open(arguments[0], '_blank');", url);
        }
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) 
        {
            driver.switchTo().window(window);
            String url = driver.getCurrentUrl();
            if (url.contains("x.com")) 
            {
                break;
            }
        }
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement createAccountBtn = wait.until
        		(ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(),'Create account')]")));
        if (createAccountBtn.isEnabled()) {
            System.out.println("Create Account button is enabled");
            js.executeScript("arguments[0].click();", createAccountBtn);
        } else 
        
        {
            System.out.println("Create Account button is disabled");
        }
        
        
        WebElement nameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")));
        nameField.sendKeys("sakshi");
        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("email")));
        emailField.sendKeys("sakshimathe0@gmail.com");
        Select month =
                new Select(driver.findElement(By.xpath("(//select)[1]")));
        month.selectByVisibleText("May");
        Select day =
                new Select(driver.findElement(By.xpath("(//select)[2]")));
        day.selectByVisibleText("15");
        Select year =
                new Select(driver.findElement(By.xpath("(//select)[3]")));
        year.selectByVisibleText("2000");
        driver.findElement(By.xpath("//span[contains(text(),'Next')]")).click();
        driver.switchTo().window(parentWindow);
    }
	
	@Test(priority = 1, groups = "twitterYtScreenshot")
	public void youtube() throws InterruptedException, IOException {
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
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for(String window : allWindows) {
            driver.switchTo().window(window);
            String url = driver.getCurrentUrl();
            if(url.equals("https://www.youtube.com/user/nopCommerce")) {
                break;
            }
        }
        Thread.sleep(2000);
        
        LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":", "-");
		String fileName = "ytHome"+dynamic;
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("/home/sakshi/Desktop/automation/testYantra/screenshot"+fileName+".png");
		FileUtils.copyFile(from, to);
        
        WebElement searchField = driver.findElement(By.xpath("//input[contains(@name,'search_query')]"));
        if (searchField.isDisplayed()) 
        
        {
            System.out.println("searchField is displayed");
            searchField.sendKeys("Ms Dhoni");
            searchField.sendKeys(Keys.ENTER);
        } else 
        {
            System.out.println("searchField is not displayed");
        }
        
        driver.switchTo().window(parentWindow);
        
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                driver.close();
            }
        }
        driver.switchTo().window(parentWindow);

	}

}