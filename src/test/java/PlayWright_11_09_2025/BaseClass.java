package PlayWright_11_09_2025;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.awt.*;
import java.nio.file.Paths;

public class BaseClass {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        // ✅ Use class-level context variable (not local)
        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setRecordVideoDir(Paths.get("videos/")) // Folder for videos
                        .setRecordVideoSize(1280, 720)          // Optional resolution
                        .setPermissions(java.util.List.of("geolocation")) // Allow location
        );

        page = context.newPage();

        // ✅ Set viewport size (fullscreen)
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        page.setViewportSize(screenSize.width, screenSize.height);
    }

    @AfterMethod
    public void tearDown() {
        try {
            Thread.sleep(5000); // optional wait for final actions to be captured
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // ✅ Close context first (to save video)
        if (context != null) {
            context.close(); // Video gets written here
        }

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }
    }
}
