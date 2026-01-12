package Pages;

import org.testng.Assert;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import Base.BasePage;

public class LoginPage extends BasePage {
    public LoginPage(Page page) {
        super(page);
    }

    public void login(String email, String pwd) {
        page.click("text=Log in");
        page.fill("#Email", email);
        page.fill("#Password", pwd);
        page.click("input[value='Log in']");
        
        Locator errorMessage = page.locator("div.validation-summary-errors");

        if (errorMessage.isVisible()) {
            String errorText = errorMessage.innerText();
            System.out.println("Login Error Message:");
            System.out.println(errorText);
            Assert.fail("Login failed:\n" + errorText);
        }
    }
}