package login_Singup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckLogo {
	
	String logosymbol="//img[@src='assets\\img\\zipmed_logo.png']";
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://stageadmin.zipmeds.app/#/login");
		//String logosymbol="//img[@src='assets\\img\\zipmed_logo.png']";
		
		
		
		WebElement logotest=driver.findElement(By.xpath("//img[@src='assets\\img\\zipmed_logo.png']"));
		
		boolean islogo=driver.findElements(By.xpath("logosymbol")).size()>0;
		
		if(islogo) {
			System.out.println("Logo is present on the scrteen");
		}else {
			System.out.println("Logo is not present the screen");
		}
		
		
	}

}
