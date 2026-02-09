package DMT_25K_JIOPAY_BBPS;

import com.microsoft.playwright.Page;
//import utils.OTPManager;

public class LoginPage {

    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String username, String password) {

        page.navigate("https://swiftqc.quicksekure.com/");
        page.fill("#txtUserName", username);
        page.fill("#txtPassword", password);
        page.click("#btnLogin");

        // 🔥 OTP logic handled via config
        String otp = OTPManager.getOTP();

        page.waitForSelector("#txtOtp");
        page.fill("#txtOtp", otp);
        page.click("#btnOtpLogin");
    }
}
