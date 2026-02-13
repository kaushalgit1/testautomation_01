package login_Singup;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Scanner1 {

	public static void main(String[] args) {

		/*
		 * System.setProperty("webdriver.chrome.driver",
		 * "C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"
		 * );
		 * 
		 * WebDriver driver;
		 */

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Browser name");
		String browser = sc.nextLine();

		WebDriver driver=null;

		if (browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\kaira\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.gecko.driver",
					"C:\\Users\\kaira\\Downloads\\geckodriver-v0.36.0-win32\\geckodriver.exe");
			driver = new FirefoxDriver();
		} else {
			System.out.println("Enter wrong name");
		}

		driver.get("https://stageadmin.zipmeds.app/#/login");
		driver.manage().timeouts().implicitlyWait(2000, TimeUnit.SECONDS);
		driver.manage().window().maximize();

	}
}
