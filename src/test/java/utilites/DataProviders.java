package utilites;

import java.io.IOException;

import org.testng.annotations.DataProvider;


public class DataProviders {
	/*
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path=".\\testData\\Testdataexcel.xlsx";
		ExcelUtility xlutil= new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("sheet1");
		int totalcell=xlutil.getCellCount("sheet1", 1);
		
		String Logindata[][]=new String [totalrows][totalcell];
		
		for(int i=1;i<=totalrows;i++ )
		{
			for(int j=0;j<totalcell;j++)
			{
				Logindata[i-1][j]=xlutil.getCellData("sheet 1", i, j);
			}
		}
		
		return Logindata;
	}
	
*/
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path="D:\\JAVA\\Opencartv1\\testData\\Testdataexcel.xlsx";//taking xl file from testData
		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("Sheet2");	
		int totalcols=xlutil.getCellCount("Sheet2",1);
				
		String logindata[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
		{		
			for(int j=0;j<totalcols;j++)  //0    i is rows j is col
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1",i, j);  //1,0
			}
		}
	return logindata;//returning two dimension array
				
	}
}
