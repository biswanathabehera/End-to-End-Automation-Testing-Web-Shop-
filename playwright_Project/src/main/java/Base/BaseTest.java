package Base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;


import Factory.PlaywrightFactory;

public class BaseTest {

	protected Page page;
	protected PlaywrightFactory factory;
	
	  @BeforeMethod
	    public void setUp() {
	        factory = new PlaywrightFactory();
	        page = factory.initBrowser("chromium");
	        page.navigate("https://demowebshop.tricentis.com/");
	    }

	    @AfterMethod
	    public void tearDown() {
	        page.context().browser().close();
	    }
	
	
}
