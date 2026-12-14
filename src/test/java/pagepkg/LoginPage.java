package pagepkg;




import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;



public class LoginPage {
	
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"header\"]/div[1]/div[3]/a")
	WebElement profilebtn;
	
	@FindBy(xpath = "//*[@id=\"header\"]/div[1]/div[3]/div[2]/button")
	WebElement profileicontodropdwnbtn;
	
	@FindBy(xpath ="//*[@id=\"header\"]/div[1]/div[3]/div[2]/aside/div/div/a[1]/div[1]/div")
	WebElement myprofile;
	
	@FindBy(id = "email")
	WebElement username;
	
	@FindBy(id = "Password")
	WebElement password;
	
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div/div[1]/div/div/div/div/form/div[6]/button")
	WebElement loginbtn;
	
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div/div[1]/div[1]/h2")
	WebElement mywishlisttext;
	
	@FindBy(xpath = "//*[@id='root']/main/div[3]/div/div/div[1]/div[1]/h2")
	WebElement wishlistHeading;
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void clickProfile() {
		profilebtn.click();
	}
	public void loginCredentials(String namedata, String pswdata) {
		username.clear();
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(20));

	    wait.until(ExpectedConditions
	            .visibilityOf(username));
		username.sendKeys(namedata);
		password.clear();
		password.sendKeys(pswdata);
		
	}
	public void clickLogin() {
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(20));

	    wait.until(ExpectedConditions
	            .elementToBeClickable(loginbtn));
		loginbtn.click();
	
	}
	
	public void loginSuccess() {

	    SoftAssert soft = new SoftAssert();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.visibilityOf(wishlistHeading));

	    String actual = wishlistHeading.getText();
	    String expected = "MY WISHLIST";

	    soft.assertEquals(actual, expected, "Login failed");

	    if (actual.equals(expected)) {
	        System.out.println("Login successful");
	    }

	    soft.assertAll();
	}
		
		
		
		
	
	
	
	
	

}
