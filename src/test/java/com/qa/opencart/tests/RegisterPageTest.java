package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.Utils.ExcelUtil;
import com.qa.opencart.Utils.StringUtils;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.errors.AppError;

public class RegisterPageTest extends BaseTest{

	@BeforeClass
	public void regSetup() {
		regPage=loginpage.navigateToRegisterPage();
		
	}
	
	@DataProvider
	public Object [] [] userRegTestData() {
		return new Object [] [] {
			{"anmol", "selenium","3457920945" , "anmol@123", "yes"},
			{"Rudra", "selenium","4834579249" , "rudra@123", "yes"},
			{"shree", "selenium","2345792044" , "shree@123", "yes"}
		};
	}
	
	@DataProvider
	public Object[][] userRegTestSheetData() {
		return ExcelUtil.getTestData(AppConstants.REGISTER_SHEET_NAME);
	}
	
	@Test(dataProvider="userRegTestSheetData")
	public void userRegistrationTest(String firstName, String lastName, String telephone, String password, String subscribe)  {
		
		Assert.assertTrue
		(regPage.userRegister(firstName, lastName, StringUtils.getRandomEmailId(),telephone, password, subscribe),
				AppError.USER_REG_NOT_DONE);
	}
}
