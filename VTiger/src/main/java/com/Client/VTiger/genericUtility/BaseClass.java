package com.Client.VTiger.genericUtility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass 
{
@BeforeSuite
public void bsConfigM()
{
	System.out.println("before suite");
	System.out.println("databse connected");
}
@AfterSuite
public void asConfigM()
{
	System.out.println("after suite");
	System.out.println("database close");
}
@BeforeClass
public void bcConfigM()
{
	System.out.println("before class");
	System.out.println("launch browser");
}
@AfterClass
public void acConfigM()
{
	System.out.println("after class");
	System.out.println("close browser");
}
@BeforeMethod
public void bmConfigM()
{
	System.out.println("before method");
	System.out.println("login to app");
}
@AfterMethod
public void amConfigM()
{
	System.out.println("after method");
	System.out.println("logout from app");
}
}
