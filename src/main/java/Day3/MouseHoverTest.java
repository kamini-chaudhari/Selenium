package Day3;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Day2.BaseTest;

public class MouseHoverTest extends BaseTest {

	public static void main(String[] args) throws Exception {
	    launchBrowser("chrome");
	    goToURL("https://qa-tekarch.firebaseapp.com/");

	    WebElement userName = driver.findElement(By.id("email_field"));
	    enterText(userName, "admin123@gmail.com", "username filed");

	    WebElement password = driver.findElement(By.id("password_field"));
	    enterText(password, "admin123", "password filed");

	    WebElement loginButton = driver.findElement(By.tagName("button"));
	    clickElement(loginButton, "Login Button");

	    Thread.sleep(4000);

	    WebElement switchToEle = driver.findElement(By.xpath("//*[@id=\"user_div\"]/div[1]/div[1]/button"));
	    Actions actions = new Actions(driver);
	    actions.moveToElement(switchToEle).build().perform();
	    
	    Thread.sleep(4000);

	    System.out.println("Action process complete");
	    
	    WebElement alertMenu = driver.findElement(By.linkText("Alert"));
	    alertMenu.click();

	    System.out.println("AlertMenu clicked");
	    	    
	    
	    /*
	    WebElement windowAlert = driver.findElement(By.xpath("//*[@id=\"user_div\"]/div[2]/div[1]/button[1]"));
	    windowAlert.click();
	    Thread.sleep(3000);
	    Alert alert = driver.switchTo().alert();
	    System.out.println(alert.getText());
	    alert.accept();
	    */

	    //WebElement promptAlert = driver.findElement(By.xpath("//*[@id=\"user_div\"]/div[2]/div[1]/button[2]"));
	    WebElement promptAlert = driver.findElement(By.xpath("//button[text()='Promt Alert']"));
	    promptAlert.click();
	    Thread.sleep(3000);

	    Alert alert = driver.switchTo().alert();

	    System.out.println(alert.getText());

	    alert.sendKeys("TekArch");
	    Thread.sleep(3000);

	    alert.accept();

	    System.out.println("Alert handled");

	    closeBrowser();
	}

}
