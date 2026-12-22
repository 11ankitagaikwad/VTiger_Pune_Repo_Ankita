package com.client.VTiger.Organization;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.BaseClass;

public class CreateOrgTest extends BaseClass
{
	@Test
	public void createOrgTest()
	{
		System.out.println("create org test method");
		Assert.fail();
	}
	@Test(enabled = false)
	public void updateOrgTest()
	{
		System.out.println("update org test method");
	}
	@Test(dependsOnMethods = "createOrgTest")
	public void getOrgTest()
	{
		System.out.println("get org test method");
	}
	@Test
	public void deleteOrgTest()
	{
		System.out.println("delete org test method");
	}
}
