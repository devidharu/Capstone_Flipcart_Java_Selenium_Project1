package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import Capstone.Flipcart.BaseClass;
import Capstone.Flipcart.BaseClass.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;




public class homePage extends BaseClass {
	
	public static By searchBox=By.xpath("//input[@name='q']");
	public static By randomClick=By.xpath("//picture[@title='Flipkart']");
	public static By searchResult1=By.xpath("(//div[@class='RG5Slk'])[1]");
	public static By addCart=By.xpath("//button[contains(text(),'Add to cart')]");
	public static By gotoCart=By.xpath("(//a[@title='Cart'])[1]");
	public static String url="https://www.flipkart.com/";
	
	@BeforeSuite
	public void StartSuite() {
		launch(url);	
	}	
	
	
	
//	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
	
	@Test
	public void capStone() throws InterruptedException {
		
		Thread.sleep(10000);
		productPage.productSearch();
		cartPage.verifyCart();
		
//		click(randomClick);
//		Thread.sleep(5000);
		
//		click(searchBox);
//		
//		Thread.sleep(2000);
//		sendKeys(searchBox,"macbook air m3");
//		sendKeys(searchBox,Keys.ENTER);
//		
//		Thread.sleep(5000);
//		click(searchResult1);
		
//		Thread.sleep(3000);
//		switchTab();
//		
//		Thread.sleep(12000);
//		click(addCart);
//		
//		Thread.sleep(15000);
//		scrollToTop();
//		Thread.sleep(2000);
//		click(gotoCart);
//		
//		String cartItem = driver.findElement(By.xpath("//a[contains(text(),'macbook air m3')]")).getText(); 
//		Assert.assertTrue("macbook air m3 not found in cart!", cartItem.contains("macbook air m3"));
	}
	
	@AfterSuite
	public void FinishSuite() {
	driver.close();	
	}		

}
