package HelperMethod;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;
import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class CreatingDependancies {
	
	
	@Test(priority=1)
	public void register() {
		fail("defect in register");
	    System.out.println("I am register");
	    
	  }
	
	@Test(priority =1,dependsOnMethods = "register")
	
	
	public void login() {
		
	    System.out.println("I am register");
	    
	    
}
	@Test(priority =2,dependsOnMethods = {"register","login"})


    public void homePage() {
	fail("defect in register");
    System.out.println("I am register");
    
    
	
}

}




