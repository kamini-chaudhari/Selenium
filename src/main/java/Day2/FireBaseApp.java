package Day2;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;


import java.io.File;
import java.nio.file.Files;


public class FireBaseApp extends BaseTest {

	public static void main(String[] args) throws Exception {
		String expected = "Student Registration Form2";

		// 1. Setup & Login Sequence
		launchBrowser("chrome");
		goToURL("https://qa-tekarch.firebaseapp.com/");

		WebElement userName = driver.findElement(By.id("email_field"));
		enterText(userName, "admin123@gmail.com", "username filed");

		// Verifying the entered value
		String data = userName.getAttribute("value");
		System.out.println("Entered Username: " + data);

		WebElement password = driver.findElement(By.id("password_field"));
		enterText(password, "admin123", "password filed");

		WebElement loginButton = driver.findElement(By.tagName("button"));
		clickElement(loginButton, "Login Button");

		Thread.sleep(4000);

		String actual = driver.findElement(By.tagName("h1")).getText();

		// Locate the specific container to capture in case of failure
		WebElement form_container = driver.findElement(By.cssSelector(".container"));

		// Validate the test case
		if (actual.equals(expected)) 
		{
			System.out.println("testcase passed");
		} 
		else 
		{
			System.out.println("testcase failed");

			// Capture screenshot of the form container on failure
			File src = form_container.getScreenshotAs(OutputType.FILE);

			// Define the destination path within your project directory
			File destFile = new File(System.getProperty("user.dir") + "/Screenshot/StudentForm1.png");

			// Copy the captured screenshot to the destination
			Files.copy(src.toPath(), destFile.toPath());
		}
		// 4. Cleanup
		closeBrowser();
	}


}