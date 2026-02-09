package Docker_First_Project;

import com.microsoft.playwright.Page;
import org.testng.annotations.Test;

public class Login_Swift_Money extends  Base_Class  {
    public Login_Swift_Money(Page page) {
        Base_Class.Set_up(); // ensures page/browser are ready
    }
    @Test
    public void Open_Swift_money_Portal(){
        page.navigate("https://swiftqc.quicksekure.com/Login.aspx");

}
@Test
public void Login_Swift_Portal_Process(String Username,String Password){
        page.fill("//input[@name='txtUserName']",Username);
        page.fill("//input[@name='txtPassword']",Password);
        page.click("//a[@id='btnLogin']");


    }
}
