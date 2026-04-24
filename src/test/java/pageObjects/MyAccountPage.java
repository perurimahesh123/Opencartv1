package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h2[normalize-space()='My Account']") WebElement LoginConfirmation;
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement Logout;
	public boolean AccountLogin()
	{
		return(LoginConfirmation.isDisplayed());
	}
	public void AccLogout()
	{
		Logout.click();
	}
	}


