package Pages;

import Base.BasePage;
import com.microsoft.playwright.Page;

public class ProductPage extends BasePage {

    private final String cartQty = ".cart-qty";

    public ProductPage(Page page) {
        super(page);
    }

    public int getCartItemCount() {
        String qty = page.textContent(cartQty);
        return qty == null ? 0 : Integer.parseInt(qty.replaceAll("[^0-9]", ""));
    }
}
