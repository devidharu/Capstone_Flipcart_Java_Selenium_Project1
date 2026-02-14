package pages;

import org.openqa.selenium.By;

import Capstone.Flipcart.BaseClass;
import junit.framework.Assert;

public class cartPage extends BaseClass {
	
	public static By addCart=By.xpath("//button[contains(text(),'Add to cart')]");
	public static By gotoCart=By.xpath("/html/body/div[1]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/header/div[2]/div[3]/div/a[2]");
	
public static void verifyCart() throws InterruptedException {
	
	Thread.sleep(3000);
	switchTab();
	
	Thread.sleep(12000);
	click(addCart);
	
	Thread.sleep(15000);

	String cartItem = driver.findElement(By.xpath("//a[contains(text(),'macbook air m3')]")).getText(); 
	Assert.assertTrue("macbook air m3 not found in cart!", cartItem.contains("macbook air m3"));
}
}

