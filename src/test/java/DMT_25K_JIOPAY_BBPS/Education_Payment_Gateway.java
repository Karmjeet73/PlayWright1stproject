package DMT_25K_JIOPAY_BBPS;

import com.microsoft.playwright.Page;

import java.util.List;
//import utils.ConfigReader;

public class Education_Payment_Gateway {

    private Page page;

    public Education_Payment_Gateway(Page page) {
        this.page = page;
    }

    public void completeEducationPayment() {

        // Navigate
        page.click("//*[@id='MainMenu']/ul/li[2]/a");
        page.click("//*[@id='MainMenu:submenu:10']/li[15]/a");
        page.click("//*[@id='Advishide']");

        // Mobile from config
        page.fill("#ContentPlaceHolder1_txt_Mobile",
                ConfigReader.get("edu.mobile"));
        page.click("#ContentPlaceHolder1_btn_search");
        page.waitForTimeout(2000);

        page.evaluate("window.scrollBy(0,500)");
        page.click("#ContentPlaceHolder1_declaration");
        page.click("#ContentPlaceHolder1_btn_Submit");

        // PG OTP from DB
        String otpPg = dbutils.getPG_OTP();
        page.waitForSelector("#ContentPlaceHolder1_otp_verify");
        page.fill("#ContentPlaceHolder1_otp_verify", otpPg);

        // Course type from config
        List<String> courseTypes = ConfigReader.getList("edu.courseType");

        for (String courseType : courseTypes) {
            page.selectOption("#ContentPlaceHolder1_ddlCourseType", courseType);
        }
        page.click("#ContentPlaceHolder1_BtnPayNow");

        // Open PG Window
        Page pgPage = page.waitForPopup(() -> {
            page.click("#alertify-ok");
        });

        pgPage.waitForLoadState();

        // Card details from config
        pgPage.fill("input[placeholder='Card Number']",
                ConfigReader.get("pg.card.number"));

        pgPage.fill("input[placeholder='MM/YY']",
                ConfigReader.get("pg.card.expiry"));

        pgPage.fill("input[placeholder='Card Holder Name']",
                ConfigReader.get("pg.card.holder"));

        pgPage.fill("input[placeholder='CVV']",
                ConfigReader.get("pg.card.cvv"));

        pgPage.click("//*[@id='root']//button");
        pgPage.waitForSelector("#random-number");

        // Enter PG OTP digits
        String otp = pgPage.locator("#random-number").innerText().trim();
        for (int i = 0; i < otp.length(); i++) {
            pgPage.locator("#digit" + (i + 1))
                    .fill(String.valueOf(otp.charAt(i)));
        }

        pgPage.locator("#displayText").click();
        pgPage.waitForTimeout(2000);
        pgPage.click("//*[@id='proceed-button']");
        pgPage.close();

        System.out.println("✅ Education payment completed successfully");
    }
}
