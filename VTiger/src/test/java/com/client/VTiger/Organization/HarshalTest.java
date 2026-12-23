package com.client.VTiger.Organization;

import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.FileUtility;

public class HarshalTest 
{
	@Test
	public void EveningBreak()
	{
		System.out.println("I want Tea Break at 5:15 pm");
		FileUtility fu=new FileUtility();
		String browser = fu.getDataFromProperty("browser");
		System.out.println(browser);
	
	}

}
