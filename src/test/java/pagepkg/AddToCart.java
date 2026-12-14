package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class AddToCart {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"summaryRoot\"]/div/div[3]/div/div[2]/button")
	WebElement proceedtockoutbtn;
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div[2]/div[1]/div[2]/div[2]/div/div/div/button")
	WebElement addAdressbtn;
	@FindBy(xpath = "//button[contains(@aria-label,'Toggle mini cart')]")
	WebElement cartbtn;
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div[1]/div/div/div/button")
	WebElement carttext;
	
	
	public AddToCart(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void openCart() {
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(20));

	    wait.until(ExpectedConditions
	            .elementToBeClickable(cartbtn)).click();
	}
	
	public void checkout() {
		WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions
                .elementToBeClickable(proceedtockoutbtn)).click();
		
	}

	public void addAdress() {
		WebDriverWait wait = new WebDriverWait(
		        driver, Duration.ofSeconds(15));

		wait.until(ExpectedConditions.visibilityOf(addAdressbtn));

		Actions act = new Actions(driver);
		act.scrollToElement(addAdressbtn).perform();

		wait.until(ExpectedConditions
		        .elementToBeClickable(addAdressbtn)).click();
		
		
	}
	public void cartSuccess() {

	    SoftAssert soft = new SoftAssert();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.visibilityOf(carttext));

	    String actual = carttext.getText();
	    String expected = "Shopping Cart";

	    soft.assertEquals(actual, expected, "cartopen failed");

	    if (actual.equals(expected)) {
	        System.out.println("Cart open successful");
	    }

	    soft.assertAll();
	}
}
