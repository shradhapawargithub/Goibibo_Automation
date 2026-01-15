package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	//variables and variables declaration
	@FindBy (xpath = "//a[text()='Login']")
	private WebElement loginBtn;
	
	@FindBy (xpath = "//span[contains(@class,'sc-koXPp bDtzaf')]")
	private WebElement hidden_popup;
	
	@FindBy (xpath = "//span[text()='Flights']")
	private WebElement flightsOPtion;
	
	@FindBy (xpath = "//li[contains(@data-cy,'oneWayTrip')]")
	private WebElement oneWayBtn;
	
	@FindBy (xpath = "//span[text()='From']/following::input[1]")
	private WebElement fromCity;
	
	@FindBy (xpath = "//span[text()='PNQ']")
	private WebElement fromCityName;
	
	@FindBy (xpath = "//span[text()='To']/following::input[1]")
	private WebElement toCity;
	
	@FindBy (xpath = "//span[text()='HYD']")
	private WebElement toCityName;
	
	@FindBy (xpath = "//span[text()='Departure']")
	private WebElement departure;
	
	@FindBy (xpath = "//div[contains(@aria-label,'Fri Feb 20 2026')]")
	private WebElement travelDate;
	
	@FindBy (xpath = "//span[text()='Travellers & Class']")
	private WebElement travellersAndClass;
	
	@FindBy (xpath = "//li[contains(@data-cy,'adults-2')]")
	private WebElement passengers;
	
	@FindBy (xpath = "//li[contains(text(),'Economy/Premium Economy')]")
	private WebElement travelclass;
	
	@FindBy (xpath = "//button[text()='APPLY']")
	private WebElement applyBtn;
	
	@FindBy (xpath = "//a[contains(text(),'Search')]")
	private WebElement searchBtn;
	
	private WebDriver driver;
	private WebDriverWait wait;
	
	
	//Constructor // variable initialization
	public HomePage(WebDriver driver)
	{
		//To initialize the all WebElement of this class
		PageFactory.initElements(driver, this);
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(120));
	}

	//Methods - Actions on WebElement // variables use
	public void hiddenPopupHandling() {
		wait.until(ExpectedConditions.elementToBeClickable(hidden_popup));
		this.hidden_popup.click();
	}
	
	public void ClickOnFlightsOption() {
		 wait.until(ExpectedConditions.elementToBeClickable(flightsOPtion));
				this.flightsOPtion.click();
	}
	
	public void selectOneWayBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(oneWayBtn));
		this.oneWayBtn.click();
	}
	
	public void enterFromCity(String Pune) {
		wait.until(ExpectedConditions.elementToBeClickable(fromCity));
		this.fromCity.click();
		this.fromCity.sendKeys(Pune);
		wait.until(ExpectedConditions.elementToBeClickable(fromCityName));
		this.fromCityName.click();
	}
	
	public void enterToCity(String Hyderabad) {
		wait.until(ExpectedConditions.elementToBeClickable(toCity));
		this.toCity.click();
		this.toCity.sendKeys(Hyderabad);
		wait.until(ExpectedConditions.elementToBeClickable(toCityName));
		this.toCityName.click();
	}
	
	
	public void clickOnDeparture() {
		wait.until(ExpectedConditions.elementToBeClickable(departure));
		this.departure.click();
	}
	
	public void clickOnTravelDate() {
		wait.until(ExpectedConditions.elementToBeClickable(travelDate));
		this.travelDate.click();
	}
	
	public void clickOnTravellersAndClass() {
		 wait.until(ExpectedConditions.elementToBeClickable(travellersAndClass));
		 this.travellersAndClass.click();
	}
	
	public void selectPassengers() {
		wait.until(ExpectedConditions.elementToBeClickable(passengers));
		this.passengers.click();
	}
	
	public void selectTravelClass() {
		wait.until(ExpectedConditions.elementToBeClickable(travelclass));
		this.travelclass.click();
	}
	
	public void clickOnApplyBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(applyBtn));
		this.applyBtn.click();
	}
	
	public void clickOnSearchBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
		this.searchBtn.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
