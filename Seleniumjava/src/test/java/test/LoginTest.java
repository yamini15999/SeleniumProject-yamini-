package test;

import org.testng.annotations.Test;
import Base.BaseTest;
import page.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("admin");
        login.enterPassword("password123");
        login.clickLogin();
    }
}