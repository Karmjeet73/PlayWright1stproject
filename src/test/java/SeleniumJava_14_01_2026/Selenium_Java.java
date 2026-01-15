package SeleniumJava_14_01_2026;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Selenium_Java {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://demoqa.com/automation-practice-form");

        // First Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")))
                .sendKeys("Karmjeet");

        // Last Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lastName")))
                .sendKeys("Mor");

        // Email
        WebElement userEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("userEmail"))
        );
        scrollToElement(driver, userEmail);
        userEmail.sendKeys("karmjeetmor73@gmail.com");

        // Gender (click label, not input)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='gender-radio-2']"))
        ).click();

        // Mobile Number
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userNumber")))
                .sendKeys("9729951696");

        // Date of Birth
        WebElement dobInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("dateOfBirthInput"))
        );
        scrollToElement(driver, dobInput);
        dobInput.click();

        // Year selection
        Select yearSelect = new Select(
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.className("react-datepicker__year-select")))
        );
        yearSelect.selectByVisibleText("1998");

        // Month selection
        Select monthSelect = new Select(
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.className("react-datepicker__month-select")))
        );
        monthSelect.selectByVisibleText("March");

        // Day selection
        List<WebElement> days = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//div[contains(@class,'react-datepicker__day') and " +
                                "not(contains(@class,'react-datepicker__day--outside-month'))]")
                )
        );

        for (WebElement day : days) {
            if (day.getText().equals("22")) {
                day.click();
                break;
            }
        }

        // Subjects (auto-suggestion)
        WebElement subjectsInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("subjectsInput"))
        );
        subjectsInput.sendKeys("Computer Science");
        subjectsInput.sendKeys(Keys.ENTER);

        // Hobbies (click labels, not hidden inputs)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='hobbies-checkbox-1']"))
        ).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='hobbies-checkbox-3']"))
        ).click();
        WebElement Uplaod_File = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='uploadPicture']")));
        Uplaod_File.sendKeys("C:\\Users\\karmjeet.mor\\Downloads\\RQ_JioPayCustomerEKYC_3320251212000017_16 (2).log");

        WebElement CurrentAddress = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@id='currentAddress']")));
        CurrentAddress.sendKeys("1365/29 GURUDWARA COLONY ROHTAK ROAD JIND");
        Actions actions = new Actions(driver);

// STATE
        WebElement stateInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=' css-1wa3eu0-placeholder']"))
        );
        scrollToElement(driver, stateInput);

        actions
                .click(stateInput)
                .sendKeys("NCR")
                .sendKeys(Keys.ENTER)
                .build()
                .perform();


//        WebElement Select_State =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=' css-1wa3eu0-placeholder']")));
//        CurrentAddress.click();

        WebElement cityInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='city']/div/div[1]"))
        );

        actions
                .click(cityInput)
                .sendKeys("Delhi")
                .sendKeys(Keys.ENTER)
                .build()
                .perform();
        WebElement Submit =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
        Submit.click();

    }
    // Reusable scroll method
    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element
        );
    }
}
