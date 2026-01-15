package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightSearchPage {
	
	@FindBy (xpath = "//span[text()='GOT IT']")
	private WebElement popup;
	
	@FindBy (xpath = "(//p[contains(text(),' Air India   ')])[2]")
	private WebElement airline;
	
	@FindBy (xpath = "(//span[text()='VIEW FARES'])[1]")
	private WebElement viewFares;
	
	@FindBy (xpath = "(//button[text()='BOOK NOW'])[1]")
	private WebElement bookNowBtn;
	
	private WebDriver driver;
	private WebDriverWait wait;
	
	
	//Constructor // variable initialization
	public FlightSearchPage(WebDriver driver)
	{
		//To initialize the all WebElement of this class
		PageFactory.initElements(driver, this);
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(120));
	}
	
	//Methods - Actions on WebElement // variables use
		public void PopupHandling() {
			wait.until(ExpectedConditions.elementToBeClickable(popup));
			this.popup.click();
		}
		
		public void selectFilterAirline() {
			wait.until(ExpectedConditions.elementToBeClickable(airline));
			this.airline.click();
		}
		
		public void clickOnViewFares() {
			wait.until(ExpectedConditions.elementToBeClickable(viewFares));
			this.viewFares.click();
		}
		
		public void clickOnBookNowBtn() {
			 wait.until(ExpectedConditions.elementToBeClickable(bookNowBtn));
			 this.bookNowBtn.click();

		}

}
