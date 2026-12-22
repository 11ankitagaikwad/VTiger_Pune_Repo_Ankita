package com.client.VTiger.Organization;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.BaseClass;

public class ContactTest extends BaseClass{
	@Test(priority = 1)
	public void createContactTest()
	{
		System.out.println("create contact test method");
		Assert.fail();
	}
	@Test(priority = 2)
	public void updateContactTest()
	{
		System.out.println("update contact test method");
	}
	@Test(priority = 3)
	public void getContactTest()
	{
		System.out.println("get contact test method");
	}
	@Test(priority = 4)
	public void deleteContactTest()
	{
		System.out.println("delete contact test method");
	}
	@Test
	public void t1()
	{
		System.out.println("TL update");
	}
}
