package testCases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;


@Listeners(utilities.TestListener.class)
public class TC_AccountRegistrationTest extends BaseClass {


    @Test(groups = {"Regression", "Master"})
    public void verify_account_registration() {
        try {
            logger.info("***** Starting Test case of Registration ********");
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("Clicked on my account link");

            hp.clickRegister();
            logger.info("Clicked on registration link");


            AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
            regPage.setFirstName(randomString().toUpperCase());
            regPage.setLastName(randomString().toUpperCase());
            String username= randomString() + "@gmail.com";
            logger.info("user name: {} ", username);
            regPage.setEmail(username);
            regPage.setTelephone(randomNumber());

            String password = randomAlphaNumber();
            logger.info("password: {}", password);
            regPage.setPassword(password);
            regPage.setPasswordConfirm(password);

            regPage.checkpolicy();
            regPage.clickBtnContinue();
            logger.info("Validating confirmation message");

            String confMsg = regPage.getConfirmationMsg();
            if (confMsg.equals("Your Account Has Been Created!")){
                Assert.assertTrue(true);
            }else {
                Assert.assertTrue(false);
                logger.error("Test failed...");
                logger.debug("Debug logs...");
            }
//            Assert.assertEquals(confMsg, "Your Account Has Been Created!!");
        } catch (Exception e) {
           Assert.fail();
        }
        logger.info("*********Finished the test case **********");

    }
}
