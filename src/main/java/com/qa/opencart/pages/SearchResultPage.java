package com.qa.opencart.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.Utils.ElementUtil;
import com.qa.opencart.Utils.TimeUtil;

public class SearchResultPage {

  private WebDriver driver;
  private ElementUtil eleUtil;	

	public SearchResultPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtil(driver);
	}
	
	private By searchResult=By.cssSelector("div.product-thumb");
	
	public int getSearchResultCount() {
		List<WebElement> resultcount=eleUtil.waitForVisibilityOfElementLocated(searchResult, TimeUtil.DEFAULT_TIME);
		int resultCount =resultcount.size();
		return resultCount;
	}
	
	public  ProductInfoPage selectProduct(String productName) {
		eleUtil.doClick(By.linkText(productName),TimeUtil.DEFAULT_TIME);
		return new ProductInfoPage(driver);
	}
}
