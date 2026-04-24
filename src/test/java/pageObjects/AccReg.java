package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccReg extends BasePage {
	
	public AccReg(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") WebElement txt_Firstname;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txt_Lastname;
	@FindBy(xpath="//input[@id='input-email']") WebElement txt_Email;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txt_Phonenum;
	@FindBy(xpath="//input[@id='input-password']") WebElement txt_Password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txt_CfmPassword;
	@FindBy(xpath="//input[@name='agree']") WebElement clk_Agree;
	@FindBy(xpath="//input[@value='Continue']") WebElement clk_Continue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement confirmation_Msg;
	
	
	public void firstName(String fname)
	{
		txt_Firstname.sendKeys(fname);
	}
	public void lastName(String lname)
	{
		txt_Lastname.sendKeys(lname);
	}
	public void AccEmail(String email)
	{
		txt_Email.sendKeys(email);
	}
	public void Telephone(String num)
	{
		txt_Phonenum.sendKeys(num);
	}
	public void Password(String pwd)
	{
		txt_Password.sendKeys(pwd);
	}
	public void ConfirmPassword(String cfmpwd)
	{
		txt_CfmPassword.sendKeys(cfmpwd);
	}
	public void agree() {
		clk_Agree.click();
	}
	public void Continue()
	{
		clk_Continue.click();
	}
	public String getConfirmation()
	{
		try {
			return(confirmation_Msg.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
	}
	

}
