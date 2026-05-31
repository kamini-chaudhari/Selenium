package Day7;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Day3.BaseFireBase;


public class AutoCompleteTest extends BaseFireBase {

	public static void autoComplete(String text) throws Exception {

		launchBrowser("chrome");
		goToURL("https://qa-tekarch.firebaseapp.com/"); // Replace with actual URL
		login_Firebase();
		Thread.sleep(4000);

		WebElement widgetEle = driver.findElement(By.xpath("//button[contains(text(),'Widget')]"));

		Actions actions = new Actions(driver);
		actions.moveToElement(widgetEle).build().perform();
		Thread.sleep(4000);

		WebElement autoCompleteMenu = driver.findElement(By.linkText("AutoComplete"));
		autoCompleteMenu.click();
		Thread.sleep(4000);

		System.out.println("Auto complete clicked ");

		WebElement countryField = driver.findElement(By.xpath("//input[@name='myCountry']"));
		waitForVisibilityOfElement(countryField, 30, "country field search box");
		enterText(countryField, text.substring(0, 1), "search box element");

		List<WebElement> allCountryList = driver.findElements(By.xpath("//div[@id='myInputautocomplete-list']/div"));
		System.out.println("all country size" + allCountryList.size());

		// Iterate through the suggestion list to find "India"
		for (WebElement country : allCountryList) 
		{
			if (country.getText().equalsIgnoreCase("Kuwait")) 
			{
				country.click();
				break; // Stop once the country is selected
			}
		}

		// Validation: Retrieve the value currently in the input field
		String actualCountry = countryField.getAttribute("value");

		// Compare the actual value in the field with the expected 'text' variable
		if (actualCountry.equals(text)) 
		{
			System.out.println("Testcase is passed");
		} 
		else 
		{
			System.out.println("Testcase is failed");
			TakesScreenshot screenCapture = (TakesScreenshot) driver;
		    File src = screenCapture.getScreenshotAs(OutputType.FILE);
		    File destFile = new File(System.getProperty("user.dir") + "/Screenshot/AutoComplete1.png");
		    Files.copy(src.toPath(), destFile.toPath());
		}

		// Close the browser session
		closeBrowser();	
	}
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//autoComplete("India");
		autoComplete("Kenya");

	}

}
