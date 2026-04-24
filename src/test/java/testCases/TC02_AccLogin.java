package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HoPa;
import pageObjects.MyAccountPage;
import pageObjects.loginPage;

public class TC02_AccLogin extends BaseClass{
	@Test(groups={"Regression", "Master"})
	public void MyAccLogin() throws InterruptedException
	{
		
		try
		{
		//Thread.sleep(3000);
		logger.info("....Login starting...");
		HoPa hp=new HoPa(driver);
		logger.info("opening the homepage");
		hp.myAcc();
		//Thread.sleep(2000);
		hp.myAccLogin();
		loginPage lp=new loginPage(driver);
		logger.info("opening the Loginpage");
		lp.MyAccLogin(p.getProperty("Email2"));
		lp.LoginPassword(p.getProperty("Password"));
		lp.Login();
		MyAccountPage map=new MyAccountPage(driver);
		boolean msg=map.AccountLogin();
		System.out.println(msg);
		Assert.assertEquals(msg, true, "LoginFailed"); //Assert.assertTrue(true);
		logger.info("Login sucessfullll....");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
				
	}
	

}
