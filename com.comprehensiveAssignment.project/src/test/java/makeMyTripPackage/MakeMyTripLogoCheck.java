package makeMyTripPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MakeMyTripLogoCheck {
	public static void main(String[] args) {

		// Initialize Firefox WebDriver
		WebDriver driver = new FirefoxDriver();

		try {
			// Navigate to MakeMyTrip website
			driver.get("https://www.makemytrip.com/");

			// Maximize the browser window
			driver.manage().window().maximize();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			// Xpath to locate the logo
			WebElement logo = driver.findElement(By.xpath("//div//a//img[@alt='Make My Trip']"));

			// Check if the logo is displayed
			if (logo.isDisplayed()) {
				System.out.println("✅ MakeMyTrip logo is present on the page.");
			} else {
				System.out.println("❌ MakeMyTrip logo is not visible.");
			}

		} catch (Exception e) {
			System.out.println("❌ Exception occurred: " + e.getMessage());
		} finally {
			// Close the browser
			driver.quit();
		}

	}

}