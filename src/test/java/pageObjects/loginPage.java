package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends BasePage{
	
	public loginPage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(xpath="//input[@id='input-email']") WebElement txt_LoginEmail;
	@FindBy(xpath="//input[@name='password']")WebElement txt_LoginPassword;
	@FindBy(xpath="//input[@value='Login']") WebElement clk_Login;
	
	public void MyAccLogin(String Email)
	{
		txt_LoginEmail.sendKeys(Email);
	}
	public void LoginPassword(String Pwd)
	{
		txt_LoginPassword.sendKeys(Pwd);
	}
	public void Login()
	{
		clk_Login.click();
	}

}
