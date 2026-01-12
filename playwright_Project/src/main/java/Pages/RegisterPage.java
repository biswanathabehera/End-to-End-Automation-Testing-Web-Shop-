package Pages;

import com.microsoft.playwright.Page;

import Base.BasePage;

public class RegisterPage extends BasePage  {



public RegisterPage(Page page) {
  super(page);
}


public void register(String fname, String lname, String email, String pwd) {
page.click("text=Register");

page.fill("#FirstName", fname);
page.fill("#LastName", lname);
page.fill("#Email", email);
page.fill("#Password", pwd);
page.fill("#ConfirmPassword", pwd);

page.click("#register-button");

page.locator("input.register-continue-button").click();

   }
}
