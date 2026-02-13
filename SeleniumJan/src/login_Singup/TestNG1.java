package login_Singup;

import org.testng.annotations.*;


public class TestNG1 {
	
	@Test
	public void a() {
	System.out.println("Hello a method");	
	}

	
	@BeforeSuite
	public void b() {
		System.out.println("Hello b method");
	}
	@BeforeTest
	public void c() {
		System.out.println("Hello C method");
	}
	@BeforeClass
	public void d() {
		System.out.println("Hello d method");
	}
	
	@BeforeMethod
	public void e() {
		System.out.println("Hello e method");
	}
	
	@AfterMethod
	public void f() {
		System.out.println("Hello e method");
	}
	
	@AfterClass
	public void g() {
		System.out.println("Hello g method");
	}
	
	@AfterTest
	public void h() {
		System.out.println("Hello h method");
		
	}
	@AfterSuite
	public void i() {
		System.out.println("Hello j method ");
	}

	@Test
	public void a1() {
		System.out.println("Hello a1 method");
	}
	@Test
	public void A1() {
		System.out.println("Hello A1 Method");
	}
}
