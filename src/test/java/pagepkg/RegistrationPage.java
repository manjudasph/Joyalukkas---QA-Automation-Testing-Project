package pagepkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class RegistrationPage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"header\"]/div[1]/div[3]/a")
	WebElement profilebtn;
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div/div[1]/div/div/div/div/form/div[6]/div[2]/button/span")
	WebElement signuplinkbtn;
	@FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div/div/div[1]/div/div[1]/form/div[6]/button")
	WebElement signUpbtn;
	@FindBy(id = "firstName")
	WebElement firstName;
	
	@FindBy(id = "lastName")
	WebElement lastName;
	
	@FindBy(id = "Email")
	WebElement email;
	
	@FindBy(name  = "customer.mobile_number")
	WebElement mobile;
	
	@FindBy(id = "Password")
	WebElement password;
	
	@FindBy(name = "confirm_password")
	WebElement confirm_psw;
	
	@FindBy(id = "subscribe")
	WebElement checkbox;
	
	@FindBy(xpath = "//label[@for='subscribe']")
	WebElement checkboxLabel;
	
	@FindBy(name = "gender")
	WebElement genderDropdownlist;
	
	@FindBy(className = "close_action")
	WebElement addclosebtn;
	
	@FindBy(id = "moe-dontallow_button")
	WebElement notification_notallow;
	
	
	@FindBy(xpath = "//*[@id=\"closeCookie\"]/div/div/button[2]")
	WebElement cookiesbtn;
	
	
	
	
	
	
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void titlVerify() {
		String exptitle = "Buy Jewellery Online | Online Jewellery Shopping Store India";
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.titleIs(exptitle));
		
		String acttitle = driver.getTitle();
		System.out.println(acttitle);
		Assert.assertEquals(acttitle, exptitle);
		System.out.println("title verified");
	}
	public void urlcheck() {
		String expurl = "https://www.joyalukkas.in/";
		String acturl = driver.getCurrentUrl();
		WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(30));

	    wait.until(ExpectedConditions.urlToBe(expurl));
		Assert.assertEquals(expurl, acturl);
		System.out.println("url verified");
	}
	public void clickProfile() {
		profilebtn.click();
		
	}
	public void clicksignUp() {
		signuplinkbtn.click();
	}
	public void clicksignUpbutton() {
		Actions act1 = new Actions(driver);
		
		act1.scrollToElement(signUpbtn).click(signUpbtn).perform();;
		
	}
	public void invalidRegistrationdata(String fname, String lname , String emailid , String phoneno ,String psw, String confirm_pswd) throws InterruptedException {
		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		email.sendKeys(emailid);
		mobile.sendKeys(phoneno);
		password.sendKeys(psw);
		confirm_psw.sendKeys(confirm_pswd);
		
		Select gr = new Select(genderDropdownlist);
		gr.selectByVisibleText("Male");
		gr.selectByVisibleText("Female");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript(
		    "arguments[0].scrollIntoView({block:'center'});",
		    checkboxLabel
		);
		Thread.sleep(2000);

		if (!checkbox.isSelected()) {
		    checkboxLabel.click();
		}
		
		
		
	}


	public void dateOfbirth(String date) {
		WebDriverWait wait = new WebDriverWait(
		        driver, Duration.ofSeconds(10));

		    WebElement dob = wait.until(
		        ExpectedConditions.refreshed(
		            ExpectedConditions.elementToBeClickable(
		                By.name("customer.date_of_birth")
		            )
		        )
		    );
		    dob.sendKeys(date);
	}
	

	public void closeNotification() {
		WebDriverWait wait = new WebDriverWait(
			    driver, Duration.ofSeconds(15));
		
		wait.until(ExpectedConditions
                .elementToBeClickable(cookiesbtn)).click();
        wait.until(ExpectedConditions
            .elementToBeClickable(notification_notallow)).click();
        

        wait.until(ExpectedConditions
                .elementToBeClickable(addclosebtn)).click();
        
    }
	public void takeScreenshot(String filename) throws IOException {
		File sl = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sl,  new File("./screenshot/"+filename+"full.png"));
	}

}
