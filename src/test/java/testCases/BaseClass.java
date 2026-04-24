package testCases;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	@SuppressWarnings("deprecation")
	@BeforeClass(groups= {"Sanity", "Regression", "Master"})
	@Parameters({"os","browser"})
	public void Setup(String os, String br) throws IOException, InterruptedException
	{
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilites=new DesiredCapabilities();
		
			if(os.equalsIgnoreCase("Windows"))
			{
				capabilites.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("Mac"))
			{
				capabilites.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				capabilites.setPlatform(Platform.LINUX);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
		
		switch(br.toLowerCase())
		{
		case "chrome": capabilites.setBrowserName("Chrome"); break;
		case "firefox": capabilites.setBrowserName("firefox"); break;
		case "edge": capabilites.setBrowserName("MicrosoftEdge"); break;
		default: System.out.println("no matching browser found"); return;
		}
		driver= new RemoteWebDriver(new URL("http://192.168.1.23:4444/wd/hub"),capabilites);
		}
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{

		switch(br.toLowerCase())
		{
			case "chrome": driver=new ChromeDriver(); break;
			case "edge": driver=new EdgeDriver(); break;
			case "firefox":driver=new FirefoxDriver(); break;
			default: System.out.println("Invalid broswer.."); return;
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}
	}
	@AfterClass(groups= {"Master","Regression","Sanity"})
public void TearDown()
	{
		driver.quit();
	}
	
	
	public String randomAlphabet()
	{
		@SuppressWarnings("deprecation")
		String generatedstring=RandomStringUtils.randomAlphabetic(4);
		return generatedstring;
	}
	public String randomemail()
	{
	@SuppressWarnings("deprecation")
	String generatedemail=RandomStringUtils.randomAlphanumeric(4);
	return generatedemail;
	}
	public String randomNumber()
	{
		@SuppressWarnings("deprecation")
		String generatednum=RandomStringUtils.randomNumeric(10);
		return generatednum;
		
	}
	public String randomeAplhaNum()
	{
		@SuppressWarnings("deprecation")
		String generatedpwd=RandomStringUtils.randomAlphanumeric(6);
		return generatedpwd;
	}
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;
	}
	
}


