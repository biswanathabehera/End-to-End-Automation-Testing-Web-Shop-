package DataProvider;

import org.testng.annotations.DataProvider;

import Utils.ExcelUtils;

public class TestDataProvider {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws Exception {
	//return ExcelUtils.getData("./src/main/resources/Testdata/testdata.xlsx" , "login");
	return ExcelUtils.getData("./src/main/resources/Testdata/testdata2.xlsx" , "login" );
	}
}
