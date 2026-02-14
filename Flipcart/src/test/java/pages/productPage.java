package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import Capstone.Flipcart.BaseClass;

public class productPage extends BaseClass{
	
public static By searchBox=By.xpath("//input[@name='q']");
public static By searchResult1=By.xpath("(//div[@class='RG5Slk'])[1]");

public static void productSearch() throws InterruptedException {
click(searchBox);

Thread.sleep(2000);
sendKeys(searchBox,"macbook air m3");
sendKeys(searchBox,Keys.ENTER);

Thread.sleep(5000);
click(searchResult1);

}
}
