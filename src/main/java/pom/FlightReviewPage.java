package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightReviewPage {
	
	//variables and variables declaration
		@FindBy (xpath = "//a[text()='Login']")
		private WebElement review;
		
		private WebDriver driver;
		private WebDriverWait wait;
		
		
		//Constructor // variable initialization
		public FlightReviewPage(WebDriver driver)
		{
			//To initialize the all WebElement of this class
			PageFactory.initElements(driver, this);
			this.driver = driver;
			this.wait = new WebDriverWait(driver,Duration.ofSeconds(120));
		}
		
		public void checkIfReviewPageDisplayed() {
			wait.until(ExpectedConditions.visibilityOf(review));
		}

}
