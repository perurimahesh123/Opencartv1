package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccReg;
import pageObjects.HoPa;

public class TC01_AccReg extends BaseClass{
	@Test(groups={"Sanity","Master"})
	public void AccRegTest()
	{
		try 
		{
		logger.info("Starting the Account registeration....");
		HoPa hp=new HoPa(driver);
		logger.info("opening the homepage...");
		hp.myAcc();
		hp.myAccReg();
		logger.info("opening the account reg page.....");
		AccReg acg=new AccReg(driver);
		logger.info("Enter the basic details...");
		acg.firstName(randomAlphabet());
		acg.lastName(randomAlphabet());
		acg.AccEmail(randomemail()+"@gmail.com");
		acg.Telephone(randomNumber());
		logger.info("Enter the passord....");
		String pwd=randomeAplhaNum();
		acg.Password(pwd);
		acg.ConfirmPassword(pwd);
		acg.agree();
		acg.Continue();
		
		logger.info("Verifing the account is created or not....");
		
		String ConfirmatioMsg=acg.getConfirmation();
		System.out.println(ConfirmatioMsg);
		
		if(ConfirmatioMsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed....");
			logger.debug("debug logsss...");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(ConfirmatioMsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("Account registration is completed.....");
	}


}
