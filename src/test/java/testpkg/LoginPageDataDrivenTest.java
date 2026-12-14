package testpkg;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPage;
import pagepkg.ProductPage;
import pagepkg.RegistrationPage;
import utilpkg.ExcelUtils;

public class LoginPageDataDrivenTest extends BaseClass {
	
	 @DataProvider(name = "loginData")
	    public Object[][] getData() throws IOException {

	        String path = "E:\\automation_project\\datasheet.xlsx";

	        return ExcelUtils.getTestData(path, "Sheet1");
	    }

	    @Test(priority = 1,  dataProvider = "loginData")
	    public void loginTest(String username, String password) throws InterruptedException {

	        LoginPage ob = new LoginPage(driver);

	        ob.clickProfile();
	        ob.loginCredentials(username, password);
	        ob.clickLogin();
	        
	        
	        
	    }
	    
}
