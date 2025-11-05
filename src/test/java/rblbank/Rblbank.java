package rblbank;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Rblbank {

	public static void main(String[] args) throws InterruptedException {
		 try (Playwright playwright = Playwright.create()) {
	            // Launch a Chromium browser
	            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
	                    .setHeadless(false)); // false = visible browser window

	            // Create a new browser context and page
	            BrowserContext context = browser.newContext();
	            Page page = context.newPage();

	            // Navigate to a webpage
	            page.navigate("https://swiftqc.quicksekure.com/Login.aspx");
Thread.sleep(5200);
//page.click("//*[@id='LoginHDisplay.Rc2.C2']/font/span");

	            page.waitForTimeout(5000);

	            // Close browser
	            browser.close();
	        }
	    }

	} 


