package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleDataFromExcel {

    public static void main(String[] args)
            throws EncryptedDocumentException, IOException, InterruptedException {

        FileInputStream fis =
                new FileInputStream("/home/sakshi/Desktop/dwsLogin.xlsx");

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sh = wb.getSheet("Sheet1");

        int row = sh.getPhysicalNumberOfRows();
        int column = sh.getRow(0).getPhysicalNumberOfCells();

        System.out.println("row :" + row);
        System.out.println("column :" + column);

        String[][] str = new String[row][column];

        for (int i = 0; i < row; i++) {

            for (int j = 0; j < column; j++) {

                str[i][j] = sh.getRow(i).getCell(j).toString();

                System.out.println(str[i][j]);
            }

            System.out.println("======================");
        }

        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demowebshop.tricentis.com/");

        // click login
        driver.findElement(By.linkText("Log in")).click();

        // enter email
        driver.findElement(By.id("Email"))
                .sendKeys(str[0][0]);

        // enter password
        driver.findElement(By.id("Password"))
                .sendKeys(str[0][1]);

        wb.close();
    }
}