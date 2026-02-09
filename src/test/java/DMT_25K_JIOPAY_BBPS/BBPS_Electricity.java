package DMT_25K_JIOPAY_BBPS;

import com.microsoft.playwright.Page;

import java.util.Arrays;

public class BBPS_Electricity {
    private Page page;

    // XPaths
    private String bbpsCmsMenu = "xpath=//*[@id='MainMenu']/ul/li[7]/a";
    private String bbpsAdhoc = "//a[contains(text(),'BBPS ADHOC')]";
    private String Electricity = "//input[@id='ContentPlaceHolder1_DataListDashboardIcon_ImageButton1_12']";
    private String Elect_Selection = "//a[@class='chosen-single']";
    private String ConsumerNumber = "#ContentPlaceHolder1_txt_AccountNumber";
    private String DepositerName1 = "#ContentPlaceHolder1_txtDepositorName";
    private String DepositerMobile1 = "#ContentPlaceHolder1_txtDepositorMobile";
    private String Submit = "#ContentPlaceHolder1_btn_RegisterBeneficiary";
    private String Hybrid_RadioButton = "//input[@id='ContentPlaceHolder1_rbtn_latePayment']";
    private String Instant_Radio_Button = "//input[@id='ContentPlaceHolder1_rbtn_InstantPayment']";
    private String PayButton = "#ContentPlaceHolder1_btn_FundTransfer";
    private String OkButton = "//*[@id='alertify-ok']";

    public BBPS_Electricity(Page page) {
        this.page = page;
    }

    public void openBBPSMenu() {
        page.click(bbpsCmsMenu);
    }

    public void selectBBPSAdhoc() {
        page.waitForSelector(bbpsAdhoc);
        page.click(bbpsAdhoc);
        page.click(Electricity);
    }

    // --- Dynamic Transaction Method ---
    // Example input:
    // new String[] {"TORRENT POWER", "12345678", "Ahmedabad", "Vikas", "9999999999"}
    public void performTransactionDynamic(String[] data) {
        System.out.println("Processing: " + Arrays.toString(data));

        String billerName = data[0];
        String accountNumber = data[1];
        String cityName = data.length > 4 ? data[2] : null;
        String depositerName = data.length > 4 ? data[3] : data[2];
        String depositerMobile = data.length > 4 ? data[4] : data[3];

        // --- Select Biller ---
        page.click(Elect_Selection);
        page.click("//li[contains(text(),'" + billerName + "')]");

        // --- Fill Account Number ---
        page.fill(ConsumerNumber, accountNumber);

        // --- Select City (Dropdown) ---
        if (cityName != null) {
            System.out.println("Selecting city: " + cityName);
            page.selectOption("#ContentPlaceHolder1_ddlCity", new String[]{cityName});
        }

        // --- Fill Depositor Info ---
        page.fill(DepositerName1, depositerName);
        page.fill(DepositerMobile1, depositerMobile);

        // --- Hybrid Transaction ---
        page.click(Submit);
        page.click(Hybrid_RadioButton);
        page.click(PayButton);
        page.waitForSelector(OkButton);
        page.click(OkButton);

        page.waitForTimeout(2000);

        // --- Instant Transaction ---
        page.click(Elect_Selection);
        page.click("//li[contains(text(),'" + billerName + "')]");
        page.fill(ConsumerNumber, accountNumber);

        if (cityName != null) {
            page.selectOption("#ContentPlaceHolder1_ddlCity", new String[]{cityName});
        }

        page.fill(DepositerName1, depositerName);
        page.fill(DepositerMobile1, depositerMobile);
        page.click(Submit);
        page.click(Instant_Radio_Button);
        page.click(PayButton);
        page.waitForSelector(OkButton);
        page.click(OkButton);

        page.waitForTimeout(2000);
    }}
