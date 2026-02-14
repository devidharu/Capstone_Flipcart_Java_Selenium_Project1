package Capstone.Flipcart;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void launch(String url) {
		
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get(url);
	}
	
	public static void click(By element) {
		
		WebElement WE=driver.findElement(element);
		WE.click();
	}
	
	public static void sendKeys(By path,String text) {
		
		driver.findElement(path).clear();
		driver.findElement(path).sendKeys(text);
	}
	
	public static void sendKeys(By path, Keys enter) {
		
		driver.findElement(path).sendKeys(enter);
		
	}
	
	
	public static void scrollUpToElement(By path) throws InterruptedException {		    
	        
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].scrollIntoView(false)", driver.findElement(path));
	        Thread.sleep(500);	    
	
	}
	
	public static void scrollToTop() throws InterruptedException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, -document.body.scrollHeight)");
        Thread.sleep(500);
    }
	
	public static void switchTab() {
		List<String> tabs = new ArrayList<>(driver.getWindowHandles());
		// Switch to tab at index 1 (second tab)
		driver.switchTo().window(tabs.get(1));
		}


}
