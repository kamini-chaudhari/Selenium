package Day2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;



import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class BaseTest {

	public static WebDriver driver;
	private static WebDriverWait wait;
	

    public static void launchBrowser(String browserName) {
        switch (browserName.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "safari":
                driver = new SafariDriver();
                break;
            default:
                System.out.println("invalid browser");
                break;
        }
    }

    public static void goToURL(String url) throws InterruptedException {
        driver.get(url);
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }
    
	public static void enterText(WebElement ele, String data, String objectName) {
        if (ele.isDisplayed()) {
            ele.clear();
            ele.sendKeys(data);
            System.out.println("Data is entered in the " + objectName);
        } else {
            System.out.println(objectName + " is not displayed");
        }
    }

    public static void clickElement(WebElement ele, String objectName) {
        if (ele.isEnabled()) {
            ele.click();
            System.out.println(objectName + " is clicked");
        } else {
            System.out.println(objectName + " is disabled");
        }
    }

    public static void selectElement(WebElement ele, String objectName) {
        if (!ele.isSelected()) {
            ele.click();
            System.out.println(objectName + " is selected");
        } else {
            System.out.println(objectName + " was already selected");
        }
    }
    
    public static void waitForAlertPresent(long timeInSec, String objectName) {
        System.out.println(objectName + " waiting for visibility of alert box for maximum of " + timeInSec + " sec");
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSec));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public static void waitForVisibilityOfElement(WebElement ele, long timeInSec, String objectName) {
        System.out.println(objectName + " waiting for visibility of WebElement for maximum of " + timeInSec + " sec");
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSec));
        wait.until(ExpectedConditions.visibilityOf(ele));
    }

    public static void waitForElementToClickable(WebElement ele, long timeInSec, String objectName) {
        System.out.println(objectName + " waiting for visibility of WebElement for maximum of " + timeInSec + " sec");
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSec));
        wait.until(ExpectedConditions.elementToBeClickable(ele));
    }
    
    public static void takeScreenshot(String filepath) {
        TakesScreenshot screenCapture = (TakesScreenshot) driver;
        File src = screenCapture.getScreenshotAs(OutputType.FILE);
        File destFile = new File(System.getProperty("user.dir") + "/Screenshot/AutoComplete1.png");
        try {
            Files.copy(src.toPath(), destFile.toPath());
            System.out.println("screenshot captured");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("problem occurred during screenshot taking");
        }
    }
    public static void closeBrowser() throws Exception {
        Thread.sleep(5000);
        driver.close();
    }
}
