package Tests;

import org.testng.annotations.Test;
import Base.BaseTest;
import DataProvider.TestDataProvider;
import Pages.*;

public class E2ETesting extends BaseTest {


	@Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
	public void demoWebShopE2E(String firstname , String lastname ,String email, String password) throws InterruptedException {

		
   // RegisterPage registerPage = new RegisterPage(page);
		
	LoginPage login = new LoginPage(page);
	ProductPage product = new ProductPage(page);
	WishListPage wlp=new WishListPage(page);
	AddToCart cart = new AddToCart(page);
	CheckOutPage checkout = new CheckOutPage(page);
	BillingAddres bill = new BillingAddres(page);
	LogOutPage logout = new LogOutPage(page);
	
	//registerPage.register(lastname , firstname ,email ,password);
	login.login(email, password);
	product.getCartItemCount();
	cart.addProductsToCart();
	cart.addProductsToWishlist();
	wlp.getWishlistCount();
	checkout.checkout();
	bill.billing();
	logout.logout();
	
	}
  
}
