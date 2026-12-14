package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.AddAddress;
import pagepkg.AddToCart;
import pagepkg.LoginPage;
import pagepkg.RegistrationPage;

public class AddressPageTest extends BaseClass {
	 @Test
	    public void addressTest() throws InterruptedException {

	        RegistrationPage rp = new RegistrationPage(driver);
	        LoginPage lp = new LoginPage(driver);
	        AddToCart ct = new AddToCart(driver);
	        AddAddress ad = new AddAddress(driver);

	        // Close advertisement and notifications
	        rp.closeNotification();

	        // Login
	        lp.clickProfile();
	        lp.loginCredentials("manjudasph.qa@gmail.com", "Manjudas@123");
	        lp.clickLogin();

	        Thread.sleep(5000);

	        // Open cart
	        ct.openCart();

	        // Proceed to checkout
	        ct.checkout();

	        Thread.sleep(5000);

	        // Open Add New Address form
	        ct.addAdress();

	        // Enter address details
	        ad.addAddress("Manjudas", "PH", "9876543210",
	                "ABC House, Ottapalam",
	                "Kerala", "India", "Palakkad", "679101");

	        Thread.sleep(10000);

	        // Save address
	         ad.clickaddresssave();
	    }

}
