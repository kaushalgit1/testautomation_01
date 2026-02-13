package login_Singup;

import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.session.ChromeFilter;

public class Loginfirst {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		// System.setProperty("webdriver.gecko.driver","C:\\Users\\kaira\\Downloads\\geckodriver-v0.36.0-win32\\geckodriver.exe");

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation", "disable-infobars"));

		WebDriver driver = new ChromeDriver(options);
		// WebDriver driver = new FirefoxDriver();

		String expectedURL = "https://stageadmin.zipmeds.app/#/login";
		driver.get(expectedURL);
		driver.manage().window().maximize();
		String currentURL = driver.getCurrentUrl();
		System.out.println("Current URL is: " + currentURL);
		System.out.println("Titlte Name is :  " + driver.getTitle());

		String username = "superadmin";
		String password = "Medify@01";

		driver.findElement(By.xpath("//input[@placeholder='Email / Username']")).sendKeys(username);
		String s = driver.findElement(By.xpath("//input[@placeholder='Email / Username']")).getAttribute("value");
		System.out.println("User enter the username");
		System.out.println("Username is : " + s);

		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		String s2 = driver.findElement(By.xpath("//input[@placeholder='Password']")).getAttribute("value");
		System.out.println("User enter the password");
		System.out.println("Password is : " + s2);

		driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click(); // button[@type='submit']
		System.out.println("User click and login into the 'Admin' Dashboard ");

		boolean b = driver.findElement(By.xpath("//input[@placeholder='Email / Username']")).isDisplayed();
		if (b == true) {
			System.out.println("Workign fine");
		} else {
			System.out.println("An account with these credentials does not exist");
		}
		Thread.sleep(3000);
		// driver.close();

	}

}
