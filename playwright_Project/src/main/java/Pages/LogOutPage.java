package Pages;

import Base.BasePage;
import com.microsoft.playwright.Page;

public class LogOutPage extends BasePage {

    public LogOutPage(Page page) {
        super(page);
    }

    public void logout() {
        page.click("text=Log out");
    }
}
