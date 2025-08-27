package makeMyTripPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class MakeMyTripFlightSearch {

	public static WebDriver driver;

	// Generic function to launch browser
	public static void launchBrowser(String url) {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);

	}

	// Generic function to click element using XPath
	public static void clickElement(String xpath) {

		driver.findElement(By.xpath(xpath)).click();

	}

	// Generic function to enter text using XPath
	public static void enterText(String xpath, String text) {

		WebElement element = driver.findElement(By.xpath(xpath));
		element.clear();
		element.sendKeys(text);

	}

	public static void main(String[] args) throws InterruptedException {

		String url = "https://www.makemytrip.com/";

		launchBrowser(url);

		// Close notification popup
		Thread.sleep(3000);
		try {
			driver.findElement(By.xpath("//span[contains(@class,'close')]")).click();
		} catch (Exception e) {
			e.printStackTrace();
		}

		// Click Flights tab
		clickElement("//li[@class='menu_Flights']");

		// Click One Way
		clickElement("//li[@data-cy='oneWayTrip']");

		// Click From and enter location
		clickElement("//label[@for='fromCity']");
		enterText("//input[@placeholder='From']", "Delhi");
		Thread.sleep(2000); // Wait for suggestion dropdown
		clickElement("//p//span[contains(text(),'New Delhi')]");

		// Click To and enter location
		clickElement("//label[@for='toCity']");
		enterText("//input[@placeholder='To']", "Mumbai");
		Thread.sleep(2000); // Wait for suggestion dropdown
		clickElement("//p//span[contains(text(),'Mumbai')]");

		// Close browser
		Thread.sleep(5000);
		driver.quit();

	}

}