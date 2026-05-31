package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class FireBaseTest {

	public static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		driver=new ChromeDriver();
		
		driver.get("https://qa-tekarch.firebaseapp.com/");
		Thread.sleep(4000);
		
		WebElement emailField = driver.findElement(By.xpath("//*[@id='email_field']"));
		emailField.sendKeys("admin123@gmail.com");

		WebElement passwordField = driver.findElement(By.xpath("//*[@id='password_field']"));
		passwordField.sendKeys("admin123");
                Thread.sleep(2000);

		
		WebElement loginButton = driver.findElement(By.tagName("button"));
		          loginButton.click();
		          Thread.sleep(4000);

	}

}
