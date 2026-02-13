package login_Singup;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RememberPassword extends Loginfirst {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		// System.setProperty("webdriver.gecko.driver","C:\Users\kaira\Downloads\geckodriver-v0.36.0-win32\\geckodriver.exe");

		WebDriver driver = new ChromeDriver();

		String expectedURL = "https://stageadmin.zipmeds.app/#/login";
		driver.get(expectedURL);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(2000, TimeUnit.SECONDS);
		String currentURL = driver.getCurrentUrl();
		System.out.println("Current URL is: " + currentURL);
				
		if (currentURL.equals(expectedURL)) {
			System.out.println("Current and expected URL martched.");
			
			String username = "superadmin";
			String password = "Medify@01";

			driver.findElement(By.xpath("//input[@placeholder='Email / Username']")).sendKeys(username);
			System.out.println("User enter the username");

			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
			System.out.println("User enter the password");

			driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click(); // button[@type='submit']
			System.out.println("User click and login into the 'Admin' Dashboard ");
			
			

			Thread.sleep(3000);

		} else {
			System.out.println("Wrong URL");
		}
		////body/app-dashboard/div[@class='app-body']/main[@class='main']/div[@class='container-fluid']/app-dashboard-analytics/app-dashboard-home/div[@class='animated fadeIn']/div[3]/div[1]/div[1]/div[1]
		/*
		 * TakesScreenshot tk=(TakesScreenshot)driver; File
		 * src=tk.getScreenshotAs(OutputType.FILE); File add=new
		 * File(System.getProperty("user.dir")+"\\Screenshot\\fullpage.png");
		 * src.renameTo(add);
		 */
		
		WebElement doctorStatistics=driver.findElement(By.xpath("//body/app-dashboard/div[@class='app-body']/main[@class='main']/div[@class='container-fluid']/app-dashboard-analytics/app-dashboard-home/div[@class='animated fadeIn']/div[3]/div[1]/div[1]/div[1]"));
		File newsrc=doctorStatistics.getScreenshotAs(OutputType.FILE);
		File doctstat=new File(System.getProperty("user.dir")+"\\Screenshot\\doctorstat;.png");
		newsrc.renameTo(doctstat);
		
		System.out.println("Taking screenshot of Doctor Statistics");
		
	}

}
