package login_Singup;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoChecking {
	
public static void main(String[] args) {
	
	
	System.setProperty("webdriver.chrome.driver","C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://www.google.com/");  ////div[@class='k1zIA rSk4se']//*[name()='svg']
	
	System.out.println("Going to check logo");
	boolean logo=driver.findElement(By.xpath("//div[@class='k1zIA rSk4se']//*[name()='svg']")).isDisplayed();
	System.out.println("checking logo");
	
	if(logo==true) {
		System.out.println("Logo is available");
	}else {
		System.out.println("logo is not available");
	}
	
	
}	
	
	
}
