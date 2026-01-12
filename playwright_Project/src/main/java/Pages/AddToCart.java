package Pages;

import Base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AddToCart extends BasePage {

	public AddToCart(Page page) {
		super(page);
	}

	public void addProductsToCart() {

		page.click("text=Books");

		// Book 1
		page.locator("div.item-box").filter(new Locator.FilterOptions().setHasText("Computing and Internet"))
				.locator("input[value='Add to cart']").click();

		// Book 2
		page.locator("div.item-box").filter(new Locator.FilterOptions().setHasText("Health Book"))
				.locator("input[value='Add to cart']").click();

		page.click("text=Apparel & Shoes");

		// Jeans
		page.locator("div.item-box").filter(new Locator.FilterOptions().setHasText("Blue Jeans"))
				.locator("input[value='Add to cart']").click();

		page.click("text=Jewelry");

		// Jewelry
		page.locator("div.item-box").filter(new Locator.FilterOptions().setHasText("Create Your Own Jewelry"))
				.locator("input[value='Add to cart']").click();
	}

	public void addProductsToWishlist() throws InterruptedException {
		
		
		page.click("text=Electronics");
		page.click("text=Cell phones");

		page.locator("//a[@title='Show details for Smartphone']").click();
		page.locator("//input[@id='add-to-wishlist-button-43']").click();
		
		page.locator("//span[text()='Shopping cart']").click();
	}
}
