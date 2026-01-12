package Pages;

import Base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

public class CheckOutPage extends BasePage {

    // discount element Locators
    private final String couponInput = "input[name='discountcouponcode']";
    private final String discountbtn=  "input[name='applydiscountcouponcode']";
     //gift Elelment
    private final String giftcard = "input[name='giftcardcouponcode']";
    private final String giftcardbtn = "input[name='applygiftcardcouponcode']";
    
    //estimate btn
    private final String estimateShippingBtn = "input[name='estimateshipping']";
    
    //country dropdown
    private final String countryDropdown = "select#CountryId";
    
    private final String shippingOptionsList = "ul.shipping-results li.shipping-option-item";
    
    //term service btn
    private final String termservice= "input[name='termsofservice']";
    

    public CheckOutPage(Page page) {
        super(page);
    }

    public void checkout() throws InterruptedException {

        // Apply coupon
    	Thread.sleep(3000);
        page.fill(couponInput, "DG2A3F3");
        page.click(discountbtn);
        
        //apply gift coupon
        page.fill(giftcard, "BISWA23");
        page.click(giftcardbtn);
        
        // 
        page.click(estimateShippingBtn);
        // Select country
        page.selectOption(countryDropdown,
                new SelectOption().setIndex(41));
        //scroll 
    	page.locator("#checkout").scrollIntoViewIfNeeded();
        
        // Print shipping options
        Locator shippingOptions = page.locator(shippingOptionsList);

        int count = shippingOptions.count();
        System.out.println("Total shipping options: " + count);

        for (int i = 0; i < count; i++) {
            System.out.println(
                "Option " + (i + 1) + ":\n" +
                shippingOptions.nth(i).innerText()
            );
        }
        
        page.click(termservice);

        page.mouse().wheel(0, 800);
        page.locator("#checkout").click();
       
        
    }
}
