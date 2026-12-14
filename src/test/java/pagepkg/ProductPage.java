package pagepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ProductPage {
	
	WebDriver driver;
	
	 @FindBy(xpath = "//*[@id='header']/div[2]/div[1]/div/div/div[5]/div/div/div[1]/ul/li/a")
	    WebElement rings;

	    @FindBy(xpath = "//*[@id=\"header\"]/div[2]/div[1]/div/div/div[5]/div/div/div[2]/div/div[1]/div/ul/li[1]/a")
	    WebElement kids;
	    
	    @FindBy(xpath = "/html/body/div[1]/main/header/div[2]/div[1]/div/div/div[5]/div/div/div[2]/div/div[1]/div/ul/li[1]/a")
	    WebElement kidslink;
	    

	    @FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/div[2]/form/section[3]/div/div[2]/div[2]/button")
	    WebElement addToWishlistBtn;

	    @FindBy(id = "toast-root")
	    WebElement wishlistSuccessMsg;
	    
	    @FindBy(xpath = "//*[@id=\"root\"]/main/div[3]/article/div/div/section/div/div[1]/div[3]/div/div[3]/a")
	    WebElement naturetracering;
	    

	
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void selectKidsRings() throws InterruptedException {

        Actions act = new Actions(driver);

        act.moveToElement(rings).perform();
        act.moveToElement(kids).perform();
//        WebDriverWait wait = new WebDriverWait(
//                driver, Duration.ofSeconds(15));
//		wait.until(ExpectedConditions
//                .elementToBeClickable(kids)).click();
//		
        kids.click(); 
        
        
    }
	// Scroll and add product to wishlist

    public void addToWishlist() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions
                .visibilityOf(addToWishlistBtn));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            addToWishlistBtn
        );

        wait.until(ExpectedConditions
                .elementToBeClickable(addToWishlistBtn)).click();
    }
    
    public void selectProduct () {
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.elementToBeClickable(naturetracering));
    	Actions act = new Actions(driver);
    	act.scrollByAmount(0, 200).perform();;
    	
    	naturetracering.click();
    }
    
//    public void verifyWishlistMessage() {
//
//        WebDriverWait wait = new WebDriverWait(
//                driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOf(wishlistSuccessMsg));
//        String msg = wishlistSuccessMsg.getText();
//        System.out.println(msg);
//
//       
//        
//    }

	
	

}
