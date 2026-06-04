package DDT;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.Data.Path;

import FileUtility.ReadFromExcel;

public class RealTimeExcel {
	 @Test

 public void main()throws   EncryptedDocumentException, IOException{
	 
 
 String username1=ReadFromExcel.singleData(Path.getDwsLogin(),"Sheet1",0,0);
 System.out.println(username1);
 
 String username2=ReadFromExcel.singleData(Path.getDwsLogin(),"Sheet1",0,1);
 System.out.println(username1);
 
 String password1=ReadFromExcel.singleData(Path.getDwsLogin(),"Sheet1",1,0);
 System.out.println(username1);
 
 String passwrod2=ReadFromExcel.singleData(Path.getDwsLogin(),"Sheet1",1,1);
 System.out.println(username1);

}
}
