package Annotations;

import org.testng.annotations.*;

public class Annotations_01 {

	@BeforeSuite
	public void method1() {
		System.out.println("M1 is executed BeforeSuite");
	}
	@AfterSuite
	public void method2() {
		System.out.println("M2 is executed AfterSuite");
	}
	@BeforeTest
	public void method3() {
		System.out.println("M3 is executed BeforeTest");
	}
	@AfterTest
	public void method4() {
		System.out.println("M4 is executed AfterTest");
	}
	@BeforeClass
	public void method5() {
		System.out.println("M5 is executed BeforeClass");
	}
	@AfterClass
	public void method6() {
		System.out.println("M6 is executed AfterClass");
	}
	@BeforeMethod
	public void method7() {
		System.out.println("M7 is executed BeforeMethod");
	}
	@AfterMethod
	public void method8() {
		System.out.println("M8 is executed AfterMethod");
	}
	@Test
	public void method9() {
		System.out.println("M9 is executed by Test");
	}
}
