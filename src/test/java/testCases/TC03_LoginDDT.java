package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HoPa;
import pageObjects.MyAccountPage;
import pageObjects.loginPage;
import utilites.DataProviders;

public class TC03_LoginDDT extends BaseClass{
	/*
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	public void MyAccDDT(String email, String pwd, String res)
	{
		
		logger.info("****Strarting TC03_logintest");
	try
	{
	HoPa hp=new HoPa(driver);
	hp.myAcc();
	Thread.sleep(2000);
	hp.myAccLogin();
	loginPage lp=new loginPage(driver);
	lp.MyAccLogin(email);
	lp.LoginPassword(pwd);
	lp.Login();
	MyAccountPage map=new MyAccountPage(driver);
	boolean msg=map.AccountLogin();
	if(res.equalsIgnoreCase("Valid"))
	{
		if(msg==true)
		{
			Assert.assertTrue(true);
			map.AccLogout();
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	if(res.equalsIgnoreCase("Invalid"))
	{
		if(msg==true)
		{
			map.AccLogout();
			Assert.assertTrue(false);
		}
		else
		{
			Assert.assertTrue(true);
		}
	}
	}
	catch(Exception e)
	{
		Assert.fail();
	}
	
	logger.info("Stoppped");
	}
*/
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)// getting data provider from different class
	public void verify_loginDDT(String email, String pwd, String exp) throws InterruptedException
	{
		logger.info("***** stating TC_003_LoginDDT ******");
		try
		{
		//HomePage
		HoPa hp=new HoPa(driver);
		hp.myAcc();
		hp.myAccLogin();
		Thread.sleep(2000);

		//Login
		loginPage lp=new loginPage(driver);
		lp.MyAccLogin(email);
		lp.LoginPassword(pwd);
		lp.Login();
			
		//MyAccount
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.AccountLogin();
		
		System.out.println(targetPage);
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage==true)
			{			
				macc.AccLogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
				macc.AccLogout();
				Assert.assertTrue(false);
				
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}catch(Exception e)
		{
			Assert.fail();
		}
		Thread.sleep(3000);
		logger.info("***** Finished TC_003_LoginDDT ******");
		
	

	}
}
