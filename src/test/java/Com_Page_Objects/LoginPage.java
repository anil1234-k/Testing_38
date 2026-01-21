package Com_Page_Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	/* Login page is divided into 3 parts
	   1) Constructor
	   2) Identifying the WebElements 
       3) Creating the Actions  */
	
	public static WebDriver driver; //Remote Webdriver
	public LoginPage(WebDriver driver) {  // Local Webdriver
		this.driver = driver;    // Ambiguity issues
		PageFactory.initElements(driver, this);
	}
		
	// 2) Identifying the WebElement
	@FindBy(id = "username")
	WebElement textusername;
	
	@FindBy(id="password")
	WebElement textPassword;
	
	@FindBy(id="login")
	WebElement buttonLogin;
	
	// 3) Creating the Actions
	public void setusername() {
		textusername.sendKeys("anwesh26");
	}
	
	public void setpassword() {
		textPassword.sendKeys("anwesh26#");
	}
	
	public void clickloginButton() {
		buttonLogin.click();
	}
}
