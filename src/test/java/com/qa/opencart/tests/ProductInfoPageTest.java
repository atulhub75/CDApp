package com.qa.opencart.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.errors.AppError;

public class ProductInfoPageTest extends BaseTest {

	@BeforeClass
	public void productInfoPageSetup() {
		accountspage=loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	@DataProvider
	public Object[] [] getSeachData(){
		return new Object[][] {
			{"macbook", "MacBook Pro"},
			{"imac", "iMac"},
			{"samsung","Samsung SyncMaster 941BW"},
			{"samsung","Samsung Galaxy Tab 10.1"},
			{"canon","Canon EOS 5D"}
		};
	}
	
	
	@Test(dataProvider="getSeachData")
	public void productHeaderTest(String searchKey,String productName) {
		searchResultPage=accountspage.doSearch(searchKey);
		productInfoPage=searchResultPage.selectProduct(productName);
		Assert.assertEquals(productInfoPage.getProductHeader(), productName, AppError.HEADER_NOT_FOUND);
	}
	
	@DataProvider
	public Object[] [] getProductImageData(){
		return new Object[][] {
			{"macbook", "MacBook Pro",4},
			{"imac", "iMac",3},
			{"samsung","Samsung SyncMaster 941BW",1},
			{"samsung","Samsung Galaxy Tab 10.1",7},
			{"canon","Canon EOS 5D",3}
		};
	}
	
	@Test(dataProvider="getProductImageData")
	public void productImagesCountTest(String searchKey,String productName,int imageCount) {
		searchResultPage=accountspage.doSearch(searchKey);
		productInfoPage=searchResultPage.selectProduct(productName);
		Assert.assertEquals(productInfoPage.getProductImageCount(), imageCount, AppError.IMAGE_COUNT_MISMATCHED);
	}
	
	
	@Test
	public void getProductInfotest() {
		searchResultPage=accountspage.doSearch("macbook");
		productInfoPage=searchResultPage.selectProduct("MacBook Pro");
		Map<String,String> productInfoMap=productInfoPage.getProductInfoMap();
		System.out.println("======ProductMap=====");
		System.out.println(productInfoMap);
	}
	
}
