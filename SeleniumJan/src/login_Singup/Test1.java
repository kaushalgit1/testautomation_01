package login_Singup;


import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) {
		
		
	System.setProperty("webdriver.chrome.driver","C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(2000, TimeUnit.SECONDS);
	driver.manage().deleteAllCookies();
	
	Dimension dm=new org.openqa.selenium.Dimension(500,500);
	driver.manage().window().setSize(dm);
	
	Point pt=new Point(550,550);
	driver.manage().window().setPosition(pt);
	
	
	
	driver.get("https://www.google.com/"); 
	
	
	
	
	
	
	
	}
	
}
