package Day3;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Day2.BaseTest;

public class BaseFireBase extends BaseTest {

	public static void login_Firebase() {
	    // Locate the email field and enter a random username
	    WebElement userName = driver.findElement(By.id("email_field"));
	    enterText(userName, "admin123@gmail.com", "username filed");

	    // Locate the password field and enter a random password
	    WebElement password = driver.findElement(By.id("password_field"));
	    enterText(password, "admin123", "password filed");

	    // Locate the login button and click it
	    WebElement loginButton = driver.findElement(By.tagName("button"));
	    clickElement(loginButton, "Login Button");
	    
	    // Using the explicit wait utility to ensure the alert is present before switching
	    waitForAlertPresent(20, "Alert Box");

	    // Switch the driver focus to the alert popup
	    Alert alert = driver.switchTo().alert();

	    // Retrieve and print the text displayed inside the alert
	    System.out.println(alert.getText());

	    // Accept the alert (clicks 'OK' or the positive confirmation)
	    alert.accept();
	}
}
