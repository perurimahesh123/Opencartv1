package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HoPa extends BasePage{

	public HoPa(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//ul[@class='list-inline']//li[@class='dropdown']") WebElement clk_Myaccount;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement clk_Register;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement clk_Login;

	public void myAcc()
	{
		clk_Myaccount.click();
	}
	public void myAccReg()
	{
		clk_Register.click();
	}
	public void myAccLogin()
	{
		clk_Login.click();
	}
}
