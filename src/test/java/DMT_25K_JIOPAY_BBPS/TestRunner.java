package DMT_25K_JIOPAY_BBPS;

import org.testng.annotations.Test;
//import utils.ConfigReader;

public class TestRunner extends BaseClass {

    @Test
    public void sampleLoginTest() throws InterruptedException {

        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");

        LoginPage loginPage = new LoginPage(page);
        loginPage.login(username, password);

        page.waitForTimeout(2000);

        Education_Payment_Gateway EPG = new Education_Payment_Gateway(page);
        EPG.completeEducationPayment();
    }
}
