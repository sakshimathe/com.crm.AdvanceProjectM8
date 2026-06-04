package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class multipleData {

    public static void main(String[] args) 
            throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("/home/sakshi/Desktop/dwsLogin.xlsx");

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sh = wb.getSheet("Sheet1");

        String[][] str = new String[10][2];

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 2; j++) {

                str[i][j] = sh.getRow(i).getCell(j).toString();

                System.out.println(str[i][j]);
            }

            System.out.println("======================");
        }

        wb.close();
    }
}