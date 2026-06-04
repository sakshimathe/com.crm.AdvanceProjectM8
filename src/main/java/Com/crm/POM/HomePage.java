package Com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(className = "ico-login")
	private WebElement login_link;
	
	@FindBy(id = "Email")
	private WebElement email;
	
	@FindBy(id = "Password")
    private WebElement password;
	
	@FindBy(css = ".button-1.login-button")
	private WebElement login_button;
	
	@FindBy(xpath= "//a[contains(text(),'Books')]")
	private WebElement books;
	
	public HomePage (WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
		
		public WebElement getloginLink()
		{
		return  login_link;
		}
		
		public WebElement getEmail()
		{
		return  email;
		}
		
		public WebElement getpassword()
		{
		return  password;
		}
		
		public WebElement getloginbutton()
		{
		return  login_button;
		}
		
		public WebElement getBooks()
		{
		return  books;
		}
}

