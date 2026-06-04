package DDT;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Data.Path;

import FileUtility.ReadFromExcel;

public class RealTimeMultiple {
	
	@Test
	public void main() throws EncryptedDocumentException, IOException, InterruptedException {
		String [][ ]str= ReadFromExcel.multipleData(Path.getDwsLogin(),"Sheet1");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		 Thread.sleep(2000);
		
		 driver.get("https://demowebshop.tricentis.com/");
		 Thread.sleep(2000);
		driver.findElement(By.className("ico-login")).click();
		
		  // enter email
        driver.findElement(By.id("Email"))
                .sendKeys(str[0][0]);

        // enter password
        driver.findElement(By.id("Password"))
                .sendKeys(str[0][1]);

	    
	     
	}

}
