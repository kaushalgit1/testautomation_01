package login_Singup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import jdk.jfr.Enabled;

public class TestNG3 {
	
	
	//@Test  1st way to skip the test case 
	public void a() {
		System.out.println("a method is here");
	}
	
	@Test
	public void a1() {
		int z;
		int x=10;
		int y=5;
		System.out.println("" + "z=x+y");
	}
	
	//second way
	@Test(enabled = false)
	public void A1() {
		System.out.println("c method ");
	}
	
	@Test
	public void A() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://stageadmin.zipmeds.app/#/login");
		driver.getTitle();
		driver.manage().deleteAllCookies();
		
		
		

	}

}
