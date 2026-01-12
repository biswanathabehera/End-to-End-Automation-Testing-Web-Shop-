package Pages;

import Base.BasePage;
import com.microsoft.playwright.Page;

public class WishListPage extends BasePage {

    private final String wishlistQty = ".wishlist-qty";

    public WishListPage(Page page) {
        super(page);
    }

    public int getWishlistCount() {
        String qty = page.textContent(wishlistQty);
        return qty == null ? 0 : Integer.parseInt(qty.replaceAll("[^0-9]", ""));
    }
}
