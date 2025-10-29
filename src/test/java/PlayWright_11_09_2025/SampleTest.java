package PlayWright_11_09_2025;

import org.testng.annotations.Test;

public class SampleTest extends BaseClass {

    @Test
    public void sampleLoginTest() throws InterruptedException {
        // ✅ Step 1: Initialize Page Objects
        LoginPage loginPage = new LoginPage(page);
        BBPS_Electricity bbps = new BBPS_Electricity(page);

        // ✅ Step 2: Login
        page.pause(); // for debugging
        loginPage.login("swiftdemo", "Merc@123");
        page.waitForTimeout(2000);

        // ✅ Step 3: Open BBPS Section
        page.pause();
        bbps.openBBPSMenu();
        page.waitForTimeout(2000);
        bbps.selectBBPSAdhoc();
        page.waitForTimeout(2000);

        // ✅ Step 4: Billers Data
        String[][] billers = {
                {"ADANI ELECTRICITY MUMBAI LIMITED", "111111111", "Karmjeet Mor", "9729951696"},
//              {"BSES YAMUNA - DELHI", "222222222", "Rajender Singh", "9876543210"},
                {"BSES RAJDHANI - DELHI", "333333333", "Amit Sharma", "9998887776"},
//              {"DHBVN - HARYANA", "4444444444","9729951696", "Sunil Kumar", "9988776655"},
                {"TATA POWER – MUMBAI", "555555555555", "Rohit Verma", "9876543211"},
//              {"UTTAR HARYANA BIJLI VITRAN NIGAM", "666666666", "Anil Sharma", "9996665554"}
        };

        // ✅ Step 5: Loop through billers and perform transactions
        for (String[] data : billers) {
            String billerName = data[0];
            String accountNo = data[1];
            String customerName = data[2];
            String mobileNo = data[3];

            bbps.performTransaction(billerName, accountNo, customerName, mobileNo);
            System.out.println("✅ Transaction performed for: " + billerName);

            // ⏳ Wait before next biller
            Thread.sleep(4000);

            // ✅ DB Verification
            DBUtils.fetchLatestRechargeTxn();
        }

        // ✅ Optional pause for manual observation
        page.pause();
    }
}
