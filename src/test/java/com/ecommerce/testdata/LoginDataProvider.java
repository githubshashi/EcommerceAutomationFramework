package com.ecommerce.testdata;

import org.testng.annotations.DataProvider;

import com.ecommerce.utilities.ExcelUtils;

public class LoginDataProvider 
{
	
	@DataProvider(name="loginData")
	public Object[][] getlogindata()
	{
		return new Object[][]
				{
					{"demouser", "testingisfun99"},
					{"locked_user","testingisfun99"},
					{"existing_orders_user","testingisfun99"}
				};
	}
	
	  @DataProvider(name = "loginDataExcel")
	    public static Object[][] getLoginData() 
	  {
	        String filePath ="src/test/resources/LoginTestData.xlsx";
	        return ExcelUtils.getExcelData(filePath, "LoginData");
	    }

}
