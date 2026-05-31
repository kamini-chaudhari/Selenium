package com.selenium.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;


public class SeleniumTest {
 
	 public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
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
		
		
		WebElement Name = driver.findElement(By.id("name"));
				Name.sendKeys("Kamini");
			      System.out.println(Name);
		          Thread.sleep(2000);

				
		WebElement LastName = driver.findElement(By.id("lname"));
		      LastName.sendKeys("Chaudhari");
		      System.out.println(LastName);
	          Thread.sleep(2000);


		WebElement PostCode = driver.findElement(By.id("postaladdress"));
		      PostCode.sendKeys("Merry loop");
		      System.out.println(PostCode);
	          Thread.sleep(2000);



	    WebElement Address = driver.findElement(By.id("personaladdress"));	
		     Address.sendKeys("Merry Loop");
	          Thread.sleep(2000);
              

	  WebElement RadioButton = driver.findElement(By.xpath("//input[@value='female']"));
	         RadioButton.click();
	          Thread.sleep(2000);
      
	   WebElement CityItem = driver.findElement(By.id("city"));       
	      Select select = new Select(CityItem);  
	      select.selectByIndex(2);
          Thread.sleep(4000);
          
          WebElement CourseName = driver.findElement(By.id("course"));       
	      Select select1 = new Select(CourseName);  
	      select1.selectByValue("mba");
          Thread.sleep(4000);

          WebElement District = driver.findElement(By.id("district"));       
	      Select select2 = new Select(District);  
	      select2.selectByIndex(3);
          Thread.sleep(5000);
	
          WebElement State = driver.findElement(By.id("state"));       
	      Select select3 = new Select(State);  
	      select3.selectByValue("btech");
          Thread.sleep(4000);
          
          
	 WebElement Pincode = driver.findElement(By.id("pincode"));
	        Pincode.sendKeys("95035");
	          Thread.sleep(2000);

	        
	  WebElement Email = driver.findElement(By.id("emailid")) ;  
	           Email.sendKeys("Abc@gmail.com");
	           Thread.sleep(2000);
	  
	           WebElement Submit = driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/span/button"));
	           Submit.click();
	           Thread.sleep(2000);
	           System.out.println("Registration Completed");
	           driver.close();
	         
	}
}
