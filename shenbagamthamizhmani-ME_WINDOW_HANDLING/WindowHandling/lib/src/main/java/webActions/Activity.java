package webActions;

import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Activity {

	WebDriver driver = null;

	/**
	 * use this method to initialize the browser.
	 */
	public WebDriver startBrowser() throws MalformedURLException {
		// Code to Launch Browser using Zalenium in Crio workspace
		final DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(BrowserType.CHROME);
		driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);

		return driver;
	}

	public static void snippet_2_2(WebDriver driver) throws InterruptedException {
		// TODO
		driver.get("https://web-locators-static-site-qa.vercel.app/Alerts");
		//First Alert
		WebElement ShowAlertButton = driver
                        .findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[1]/button/p"));
        ShowAlertButton.click();

        Thread.sleep(3000);

        driver.switchTo().alert().accept();

		//Second Alert

		WebElement ShowAgreementButton = driver
                        .findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/button/p"));
        ShowAgreementButton.click();

        Thread.sleep(3000);

        driver.switchTo().alert().accept();

		//Third Alert

		WebElement EnterRemarksButton = driver
                        .findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[3]/button/p"));
        EnterRemarksButton.click();

        Thread.sleep(3000);

        driver.switchTo().alert().sendKeys("Adding Remarks to Alert");
        driver.switchTo().alert().accept();

        WebElement enteredRemarks = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[3]/p[2]"));
        if (enteredRemarks.getText().equals("Adding Remarks to Alert")) {
                System.out.println("snippet_2_2: Remark found");
        } else {
                System.out.println("snippet_2_2: Remark not found");
        }
	}

	public static void snippet_3_2(WebDriver driver) throws InterruptedException {
		// TODO
		driver.get("https://web-locators-static-site-qa.vercel.app/Alerts");
		
        WebElement ShowAgreementButton = driver
                        .findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[4]/button/p"));
        ShowAgreementButton.click();
		Thread.sleep(5000);


        WebElement AgreeButton = driver.findElement(By.xpath("/html/body/div[2]/div[3]/div/div[2]/button[2]"));
        AgreeButton.click();
		Thread.sleep(5000);


        WebElement alertVertificationContent = driver
                        .findElement(By.xpath("//*[@id='root']/div/div[2]/div[2]/div[4]/p[2]"));

        if (alertVertificationContent.getText().equals("You have successfully shown Agreement.")){
                System.out.println("snippet_3_2: Test success");
        } else {
                System.out.println("snippet_3_2: Test fail");
        }
	}

	public static void snippet_5_2(WebDriver driver) {
		// TODO
		driver.get("https://web-locators-static-site-qa.vercel.app/Frames");

        WebElement FrameElement = driver.findElement(By.xpath("//*[@id='root']/div/div[2]/div[2]/iframe[1]"));
        driver.switchTo().frame(FrameElement);

        WebElement checkboxElement = driver.findElement(By.xpath("/html/body/div/div/div/div/div[1]/div/input"));
        checkboxElement.click();

           driver.switchTo().parentFrame();
	}

	public static void snippet_7_2(WebDriver driver) {
		driver.get("https://crio-qkart-frontend-qa.vercel.app/login");

		String[] urlArray = { "https://www.android.com/intl/en_in/", "https://www.amazon.in/ref=nav_logo",
				"https://www.google.com/", "https://www.netflix.com/in/", "https://www.redbus.in/",
				"https://in.bookmyshow.com/", "https://www.tesla.com/", "https://www.apple.com/",
				"https://www.flipkart.com/", "https://en.wikipedia.org/wiki/Main_Page" };

		JavascriptExecutor jscript = (JavascriptExecutor) driver;
		for (int i = 0; i < urlArray.length; i++) {
			jscript.executeScript("window.open('" + urlArray[i] + "');");

		}

		// TODO: Add Code to Print all the window handles of this Driver object
		Set<String> x = driver.getWindowHandles();
        for (String y : x) {
                System.out.println(y);
        }
	}

	public static void snippet_7_3(WebDriver driver) throws InterruptedException {
		// TODO
		

	driver.get("https://web-locators-static-site-qa.vercel.app/Windows");

	// Get the handle for the main window (which currently is in focus)
	String mainWindowHandle = driver.getWindowHandle();

	// Find and click on the "Launch Multiple Windows" button
	WebElement multipleWindowsBtn = driver
	.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div[2]/div[3]/button/p"));
	multipleWindowsBtn.click();

	Thread.sleep(3000);
	
	// Get all the window handles
	Set<String> window_handles = driver.getWindowHandles();

	// Close all the newly opened windows but not the main window
	for (String handle : window_handles) {
			// If not the main window, switch to it so that we can close it
			if (!handle.equals(mainWindowHandle)) {
					driver.switchTo().window(handle);
					Thread.sleep(3000);
					driver.close();
			}
	}

	// Switch back to the original window handle
	driver.switchTo().window(mainWindowHandle);
	}

	public static void main(String[] args) throws InterruptedException, MalformedURLException, ParseException {

		// Create the object of Activity class
		Activity activity = new Activity();

		// Start the browser
		WebDriver driver = activity.startBrowser();

		// Uncomment for Milestone 2 Activity 2
		// snippet_2_2(driver);

		// Uncomment for Milestone 3 Activity 2
		// snippet_3_2(driver);

		// Uncomment for Milestone 5 Activity 2
		// snippet_5_2(driver);

		// Uncomment for Milestone 7 Activity 2
		// snippet_7_2(driver);

		// Uncomment for Milestone 7 Activity 3
		snippet_7_3(driver);
	}

}
