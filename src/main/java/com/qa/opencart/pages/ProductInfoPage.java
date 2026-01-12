package com.qa.opencart.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.Utils.ElementUtil;
import com.qa.opencart.Utils.TimeUtil;

public class ProductInfoPage {
	  private WebDriver driver;
	  private ElementUtil eleUtil;
		
		public ProductInfoPage(WebDriver driver) {
			this.driver=driver;
			eleUtil=new ElementUtil(driver);
		}
		
		private By productHeader=By.cssSelector("div#content h1");
		private By productImageCount=By.cssSelector("div#content a.thumbnail");
		private By productMetaData=By.xpath("//div[@id='content']//ul[@class='list-unstyled'][1]/li");
		private By productPriceData=By.xpath("//div[@id='content']//ul[@class='list-unstyled'][2]/li");
		
		private Map<String,String> productMap;
		
		public String getProductHeader() {
			String header=eleUtil.doGetText(productHeader);
			System.out.println("product header =="+header);
			return header;
		}
		
		public int getProductImageCount() {
			int imageCount=eleUtil.waitForVisibilityOfElementLocated(productImageCount, TimeUtil.DEFAULT_TIME).size();
			System.out.println("Total images=="+ imageCount);
			return imageCount;
		}
		
		
		public Map<String, String> getProductInfoMap() {
			productMap=new HashMap<String,String>();
			productMap.put("productName", getProductHeader());
			productMap.put("productImagesCount", String.valueOf(getProductImageCount()));
			
			getProductMetaData();
			getProductPriceData();
			return productMap;
		}
		
		
		private void getProductMetaData() {
			
			List<WebElement> metaList=eleUtil.getElements(productMetaData);
			for(WebElement e:metaList) {
				String metaData=e.getText();
				String meta[]=metaData.split(":");
				String metKey=meta[0].trim();
				String metaValue=meta[1].trim();
						productMap.put(metKey, metaValue);	
			}
			
		}
		
		
		
		private void getProductPriceData() {
			List<WebElement> priceList=eleUtil.getElements(productPriceData);
			
				String productPrice=priceList.get(0).getText();
				String exTaxPrice=priceList.get(1).getText().split(":")[1].trim();
				productMap.put("productPrice", productPrice);
				productMap.put("exTaxPrice", exTaxPrice);
			
		}
}
