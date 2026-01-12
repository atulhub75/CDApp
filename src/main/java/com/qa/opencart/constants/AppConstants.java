package com.qa.opencart.constants;

import java.util.Arrays;
import java.util.List;

public class AppConstants {

	private AppConstants() {}
	
	public final static String CONFIG_FILE_PATH="./src/test/Resources/config/config.properties";
	public final static String CONFIG_QA_FILE_PATH="./src/test/Resources/config/qa.properties";
	public final static String CONFIG_DEV_FILE_PATH="./src/test/Resources/config/dev.properties";
	public final static String CONFIG_UAT_FILE_PATH="./src/test/Resources/config/uat.properties";
	public final static String CONFIG_STAGE_FILE_PATH="./src/test/Resources/config/stage.properties";

	
	public final static String LOGIN_PAGE_TITLE= "Account Login";
	public final static String ACCOUNT_PAGE_TITLE= "My Account";
	
	public final static String LOGIN_PAGE_FRACTION_URL="route=account/login";
	public final static String ACC_PAGE_FRACTION_URL="route=account/account";
	
	public final static String USER_REGISTER_SUCCESS_MESSG="Your Account Has Been Created!";
	
	
	public final static List<String> ACC_PAGE_HEADERS_LIST=
			Arrays.asList("My Account","My Orders","My Affiliate Account","Newsletter");
	
	
	public final static String REGISTER_SHEET_NAME= "register";
	
}
