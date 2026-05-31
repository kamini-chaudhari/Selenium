package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Day3.BaseFireBase;

public class WindowTest extends BaseFireBase {

	public static void main(String[] args) throws Exception {
	    launchBrowser("chrome");
	    goToURL("https://qa-tekarch.firebaseapp.com/");
	    login_Firebase();
	    
	    Thread.sleep(7000);

	    // Locate the element to hover over (Switch To element)
	    WebElement switchToEle = driver.findElement(By.xpath("//*[@id=\"user_div\"]/div[1]/div[1]/button"));

	    // Initialize the Actions class to perform a mouse hover
	    Actions actions = new Actions(driver);
	    actions.moveToElement(switchToEle).build().perform();

	    System.out.println("Action Clicked");
	    // Wait for the dropdown/menu to appear
	    Thread.sleep(4000);

	    // Locate the "Windows" menu item by its link text and click it
	    WebElement winMenu = driver.findElement(By.linkText("Windows"));
	    winMenu.click();
	    
	    System.out.println("Widnows clicked");

	    // Wait for the next action/page load
	    Thread.sleep(4000);
	}
}
