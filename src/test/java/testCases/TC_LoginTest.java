package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.ConfigReader;

public class TC_LoginTest extends BaseClass {


    @Test(groups = {"Sanity","Master"})
    public void verify_login() {
        logger.info("***********Starting TC Login************");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            logger.info("Login page......");
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(ConfigReader.getProperty("username"));
            lp.setPassword(ConfigReader.getProperty("password"));
            lp.clickLogin();


            MyAccountPage myacc = new MyAccountPage(driver);
            boolean targetPage = myacc.isMyAccountPageExits();

            Assert.assertEquals(targetPage, true, "Login Failed..");
        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("************Finished TC Login TEST************");


    }
}
