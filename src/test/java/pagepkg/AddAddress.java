package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class AddAddress {
WebDriver driver;

@FindBy(xpath = "(//aside[contains(@class,'editModal-root_open')])[last()]//input[@id='customer_firstname']")
WebElement firstName;
	
//@FindBy(xpath = "(//input[@id='customer_firstname'])[last()]")
//WebElement firstName;

@FindBy(xpath = "(//input[@id='customer_lastname'])[last()]")
WebElement lastName;

@FindBy(xpath = "(//input[@id='customer_telephone'])[last()]")
WebElement phoneNo;

@FindBy(xpath = "(//input[@id='customer_street0'])[last()]")
WebElement address;

@FindBy(xpath = "(//select[@id='region-root-1B2'])[last()]")
WebElement state;

@FindBy(xpath = "(//select[@id='country-root-k1e'])[last()]")
WebElement country;

@FindBy(xpath = "(//input[@id='customer_city'])[last()]")
WebElement city;

@FindBy(xpath = "(//input[@id='postcode-root-ttM'])[last()]")
WebElement pincode;
	
@FindBy(xpath = "(//*[@id='root']/aside/div[2]/form/div[11]/button)[last()]")
WebElement savebtn;

@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[2]/div[2]/div/div/h1")
WebElement delivertext;
	
	
	public AddAddress(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addAddress(String fname, String lname, String phone, String street,
	        String stateName, String countryName,
	        String cityName, String pin) {

		WebDriverWait wait = new WebDriverWait(
		        driver, Duration.ofSeconds(30));
		
		

		// First Name
		wait.until(ExpectedConditions.elementToBeClickable(firstName));
		firstName.click();
		firstName.clear();
		firstName.sendKeys(fname);

		// Last Name
		wait.until(ExpectedConditions.elementToBeClickable(lastName));
		lastName.clear();
		lastName.sendKeys(lname);

		// Phone Number
		wait.until(ExpectedConditions.elementToBeClickable(phoneNo));
		phoneNo.clear();
		phoneNo.sendKeys(phone);

		// Address
		wait.until(ExpectedConditions.elementToBeClickable(address));
		address.clear();
		address.sendKeys(street);

	    Select con = new Select(country);
	    con.selectByVisibleText(countryName);

	    Select st = new Select(state);
	    st.selectByVisibleText(stateName);

	    city.clear();
	    city.sendKeys(cityName);

	    pincode.clear();
	    pincode.sendKeys(pin);
	}
	public void clickaddresssave() {
		savebtn.click();
	}
	
	public void AdddressPageSuccess() {

	    SoftAssert soft = new SoftAssert();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.visibilityOf(delivertext));

	    String actual = delivertext.getText();
	    String expected = "Deliver To My Address";

	    soft.assertEquals(actual, expected, "Address Page failed");

	    if (actual.equals(expected)) {
	        System.out.println("Address Page successful");
	    }

	    soft.assertAll();
	}

}
