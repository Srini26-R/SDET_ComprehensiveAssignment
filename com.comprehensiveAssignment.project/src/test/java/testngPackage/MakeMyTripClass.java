package testngPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MakeMyTripClass {

	private static WebDriver driver;
	public String url = "https://www.makemytrip.com/";

	@BeforeMethod
	public void launchBrowser() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}

	@Test(priority = 1)
	public void logoCheck() {
		// Xpath to locate the logo
		WebElement logo = driver.findElement(By.xpath("//div//a//img[@alt='Make My Trip']"));

		// Check if the logo is displayed
		if (logo.isDisplayed()) {
			System.out.println("✅ MakeMyTrip logo is present on the page.");
		} else {
			System.out.println("❌ MakeMyTrip logo is not visible.");
		}
	}

	@Test(priority = 2)
	public void flightSearch() throws InterruptedException {
		try {
			driver.findElement(By.xpath("//span[contains(@class,'close')]")).click();
		} catch (Exception e) {
			e.printStackTrace();
		}
		// Click Flights tab
		WebElement flightsTab = driver.findElement(By.xpath("//li[@class='menu_Flights']"));
		flightsTab.click();

		// Click One Way
		WebElement oneWay = driver.findElement(By.xpath("//li[@data-cy='oneWayTrip']"));
		oneWay.click();

		// Click From and enter location
		WebElement fromCity = driver.findElement(By.xpath("//label[@for='fromCity']"));
		fromCity.click();
		WebElement fromCityText = driver.findElement(By.xpath("//input[@placeholder='From']"));
		fromCityText.sendKeys("Delhi");
		Thread.sleep(2000); // Wait for suggestion dropdown
		WebElement fromCitySuggestionDropDown = driver.findElement(By.xpath("//p//span[contains(text(),'New Delhi')]"));
		fromCitySuggestionDropDown.click();

		// Click To and enter location
		WebElement toCity = driver.findElement(By.xpath("//label[@for='toCity']"));
		toCity.click();
		WebElement toCityText = driver.findElement(By.xpath("//input[@placeholder='To']"));
		toCityText.sendKeys("Mumbai");
		Thread.sleep(2000); // Wait for suggestion dropdown
		WebElement toCitySuggestionDropDown = driver.findElement(By.xpath("//p//span[contains(text(),'Mumbai')]"));
		toCitySuggestionDropDown.click();
		Thread.sleep(2000);
	}

	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}

}