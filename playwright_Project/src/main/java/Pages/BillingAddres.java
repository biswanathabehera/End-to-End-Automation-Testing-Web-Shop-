package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

import Base.BasePage;

public class BillingAddres extends BasePage{

	private final String company = "#BillingNewAddress_Company";
	private final String  city = "#BillingNewAddress_City";
//	private final String country ="#BillingNewAddress_CountryId";
	private final String addres="#BillingNewAddress_Address1";
	private final String postal_code ="#BillingNewAddress_ZipPostalCode";
	private final String phone_no ="#BillingNewAddress_PhoneNumber";
	
	public BillingAddres(Page page) {
		super(page);
		
	}
	public void billing() throws InterruptedException {
		page.fill(company, "Biswa private limited");
		page.fill(city, "raigoda");
		page.fill(postal_code, "789456");
		page.fill(addres, "jaipur");
		page.fill(phone_no, "1234567897");
		
		page.selectOption(
			    "#BillingNewAddress_CountryId",
			    new SelectOption().setLabel("Angola")
			);

		Thread.sleep(3000);
		
		page.locator("//input[@onclick='Billing.save()']").click();
		page.locator("//input[@onclick='Shipping.save()']").click();
		page.locator("//input[@onclick='ShippingMethod.save()']").click();
		page.locator("//input[@onclick='PaymentMethod.save()']").click();
		page.locator("//input[@onclick='PaymentInfo.save()']").click();
		page.locator("//input[@onclick='ConfirmOrder.save()']").click();
		
	}

}
