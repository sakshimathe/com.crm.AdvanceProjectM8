package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import FileUtility.ReadFromExcel;
import  com.crm.Data.Path;

public class samebutDifferent {
	@DataProvider(name ="dwsLogin")
	public Object[][] sender() throws EncryptedDocumentException, IOException{
//		Object[][] obj=new Object[3][2];
//		obj[0][0]="admin01@gmail.com";
//		obj[0][1]="admin01";
//	    obj[1][0]="admin02@gmail.com";
//		obj[1][1]="admin02";
//		obj[2][0]="admin03@gmail.com";
//		obj[2][1]="admin02";
//		
		
		Object[][] obj=new Object[3][2];
		FileInputStream fis =new FileInputStream(Path.getDwsLogin());
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("sheet1");
		
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[0][1]=sh.getRow(0).getCell(1).toString();
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[1][1]=sh.getRow(1).getCell(1).toString();
		obj[2][0]=sh.getRow(2).getCell(0).toString();
		obj[2][1]=sh.getRow(2).getCell(1).toString();
		
		
		//or
		
		//String[][] obj =ReadFromExcel.multipleData(Path.getDwsLogin(),"sheet1");
		
		
		return obj;
	}

	
	
	
	@Test(dataProvider = "dwsLogin")
	public void receiver(String username,String password) {
	
	WebDriver driver = new ChromeDriver();

	 driver.manage().window().maximize();

     driver.get("https://demowebshop.tricentis.com/");

     // click login
     driver.findElement(By.linkText("Log in")).click();

     // enter email
     driver.findElement(By.id("Email"))
             .sendKeys(username);

     // enter password
     driver.findElement(By.id("Password"))
             .sendKeys(password);
     
     driver.close();

}
}

