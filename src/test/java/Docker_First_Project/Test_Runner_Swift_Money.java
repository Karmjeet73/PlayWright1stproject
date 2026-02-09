package Docker_First_Project;

import static Docker_First_Project.Base_Class.page;

public class Test_Runner_Swift_Money {
    public static void main(String[] args) {
    Login_Swift_Money LSW=new Login_Swift_Money(page);
    LSW.Open_Swift_money_Portal();
    LSW.Login_Swift_Portal_Process("swiftdemo","Merc@123");


}}
