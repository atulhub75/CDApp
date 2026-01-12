package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.Utils.ElementUtil;
import com.qa.opencart.Utils.TimeUtil;
import com.qa.opencart.constants.AppConstants;

public class AccountsPage {

  private WebDriver driver;
  private ElementUtil eleUtil;
	
	public AccountsPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver);
	}
	
	private  By headers = By.cssSelector("div#content > h2");
	private  By search = By.name("search");
	private  By logoutlink = By.linkText("Logout");
	private  By searchIcon = By.cssSelector("div#search button");
	
	public String getAccPageTitle() {
		String title=eleUtil.waitForTitleToBe(AppConstants.ACCOUNT_PAGE_TITLE, TimeUtil.DEFAULT_TIME);
		System.out.println("Acc page title :"+title);
		return title;
	}

	
	public String getAccPageURL() {
		String url=eleUtil.waitForURLToBe(AppConstants.ACC_PAGE_FRACTION_URL, TimeUtil.DEFAULT_TIME);
		System.out.println("login page title :"+url);
		return url;
	}

	public boolean isLogoutLinkExist() {
		return eleUtil.doIsDisplayed(logoutlink);
	}
	
	public List<String> getAccPageHeaders() {
		List<WebElement> headerList = eleUtil.waitForVisibilityOfElementLocated(headers,TimeUtil.DEFAULT_MEDIUM_TIME);
		List<String> headerValList = new ArrayList<String>();
		for (WebElement e : headerList) {
			String text = e.getText();
			headerValList.add(text);
		}
		
		return headerValList;
	}
	
	public boolean isSearchExist() {
		return eleUtil.doIsDisplayed(search);
	}

	
	public SearchResultPage doSearch(String searchKey) {
		System.out.println("search key: " + searchKey);
	if(isSearchExist()) {
		eleUtil.doSendkeys(search, searchKey);
		eleUtil.doClick(searchIcon);
		return new SearchResultPage(driver);
	}
	else {
		System.out.println("search result page is not available");
		return null;
	}
	}
	
	
}
