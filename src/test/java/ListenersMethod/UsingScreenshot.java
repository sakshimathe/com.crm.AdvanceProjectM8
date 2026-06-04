package ListenersMethod;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

@Listeners(com.crm.Listners.withScreenshot.class)

public class UsingScreenshot extends baseClass{
	@Test (priority = 0)
	public void main1() {
		Reporter.log("I am main1",true);
	}
	@Test (priority = 1)
	public void main2() {
		Reporter.log("I am main2",true);
		fail();
	}
	@Test (priority = 2,dependsOnMethods = "main2")
	public void main3() {
		Reporter.log("I am main3",true);
	}
	

	
	
}
