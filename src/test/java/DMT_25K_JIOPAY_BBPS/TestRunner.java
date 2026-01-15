package DMT_25K_JIOPAY_BBPS;

import org.testng.annotations.Test;

public class TestRunner extends BaseClass {

    @Test
    public void sampleLoginTest() throws InterruptedException {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("swiftdemo", "Merc@123");
        page.waitForTimeout(2000);
        Jiopay_MoneyTransfer jpm = new Jiopay_MoneyTransfer(page);
        jpm.goToMoneyTransfer();
        Thread.sleep(2000);
        Thread.sleep(4000);
        jpm.Transaction("200");

        
    }
}
