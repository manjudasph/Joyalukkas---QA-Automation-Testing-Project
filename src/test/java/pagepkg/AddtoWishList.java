package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class AddtoWishList {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"header\"]/div[1]/div[3]/a")
	WebElement wishlistopen;
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div/div[2]/div/li/div/div[2]/div/div[3]/button[2]")
	WebElement removeitem;
	
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div/div[2]/div/li/div/div[2]/div/div[3]/button[1]")
	WebElement addtocartbtn;
	
	@FindBy(xpath = "//*[@id='root']/main/div[3]/div/div/div[1]/div[1]/h2")
	WebElement wishlistHeading;
	
	
	
	
	
	
	
	
	public AddtoWishList(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void checkwishlist() throws InterruptedException {
		wishlistopen.click();
		Thread.sleep(5000);
	}
	public void deleteItem() throws InterruptedException {
		removeitem.click();
		Thread.sleep(5000);
		
	}
	public void addTocart() {
		addtocartbtn.click();
	}
	public void wishlistSuccess() {

	    SoftAssert soft = new SoftAssert();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.visibilityOf(wishlistHeading));

	    String actual = wishlistHeading.getText();
	    String expected = "MY WISHLIST";

	    soft.assertEquals(actual, expected, "Wishlist failed");

	    if (actual.equals(expected)) {
	        System.out.println("Wishlist successful");
	    }

	    soft.assertAll();
	}
	

}
