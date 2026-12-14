package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.AddAddress;
import pagepkg.AddToCart;
import pagepkg.AddtoWishList;
import pagepkg.LoginPage;
import pagepkg.ProductPage;
import pagepkg.RegistrationPage;

public class FunctionalTest extends BaseClass{
	@Test(priority = 1)	
	public void loginTest() throws InterruptedException {
		LoginPage ob = new LoginPage(driver);
		RegistrationPage rp = new RegistrationPage(driver);
		rp.closeNotification();

        ob.clickProfile();
        ob.loginCredentials("manjudasph.qa@gmail.com", "Manjudas@123");
        ob.clickLogin();
        ob.loginSuccess();
        Thread.sleep(5000); // after login wishlist is visible
        
		
	}
	
	
	@Test(priority = 2,dependsOnMethods = "loginTest")
    public void productTest() throws InterruptedException {

        ProductPage pp = new ProductPage(driver);
        pp.selectKidsRings();
        Thread.sleep(5000);
//        
        pp.selectProduct();
        Thread.sleep(10000);
        
        
        pp.addToWishlist();
        Thread.sleep(10000);     
    }

	@Test(priority = 3,dependsOnMethods =  "productTest")
	public void addWishlistTest() throws InterruptedException {
		AddtoWishList wl = new AddtoWishList(driver);
		wl.checkwishlist();
		wl.wishlistSuccess();
		wl.addTocart();
		Thread.sleep(5000);
		//wl.deleteItem();
		//productTest();
	//	wl.checkwishlist();
		
	}
	@Test(priority = 4,dependsOnMethods =  "addWishlistTest")
	public void addTocartTest() throws InterruptedException {
		AddToCart ct = new AddToCart(driver);
		ct.openCart();
		ct.cartSuccess();
		ct.checkout();
		Thread.sleep(5000);
		ct.addAdress();
	}
	@Test(priority = 5, dependsOnMethods = "addTocartTest")
	public void addaddressTest() throws InterruptedException {
		 AddAddress ad = new AddAddress(driver);
		 ad.AdddressPageSuccess();
		

		    ad.addAddress("Manjudas", "PH", "9876543210", "ABC House, Ottapalam",
		            "Kerala", "India", "Palakkad", "679101");
		 // ad.clickaddresssave();
		    Thread.sleep(10000);
	}

}
