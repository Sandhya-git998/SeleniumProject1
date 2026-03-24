package TESTNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Tng {
	@BeforeMethod
	public void pre_req() {
		System.out.println("login");
	}
	@Test
	public void tc001() {
		System.out.println("tc1");
	}
	@Test(enabled = false)
	public void tc003() {
		System.out.println("tc2 prints after tc1");
	}
	//If priority is mentioned for all methods then they will be executed according to 
	//priority, but if not all methods have it then methods without priority execute 1st
	@Test(priority = 1)
	public void tc002() {
		System.out.println("tc2");
	}
	@AfterMethod
	public void logout() {
		System.out.println("login");
	}
}
