package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.RegistrationPage;

public class RegistrationPageTest extends BaseClass {
	@Test(priority = 1)
	public void registrationTest() throws InterruptedException, IOException{
		RegistrationPage rp = new RegistrationPage(driver);
		rp.titlVerify();
		rp.urlcheck();
		rp.closeNotification();
		rp.clickProfile();
		rp.clicksignUp();
		
		rp.invalidRegistrationdata(">/@12%", ">/@12%", ">/@12%", ">/@12%", "yatheamveera", "venkata");

		rp.dateOfbirth("05111998");
		rp.clicksignUpbutton();
		rp.takeScreenshot("login");
		
		//Thread.sleep(3000);
		//rp.clicksignUpbutton();
	}

}
