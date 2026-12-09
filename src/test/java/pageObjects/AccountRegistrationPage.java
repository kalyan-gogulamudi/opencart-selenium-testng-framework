package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountRegistrationPage extends BasePage{
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastName;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;

    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtTelephone;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;

    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtPasswordConfirm;

    @FindBy(xpath = "//input[@value='0']")
    WebElement unsubNewsletter;

    @FindBy(xpath = "//label[normalize-space()='Yes']")
    WebElement subNewsletter;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkPolicy;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;

    public void setFirstName(String fname){
        txtFirstName.sendKeys(fname);
    }

    public void setLastName(String lname){
        txtLastName.sendKeys(lname);
    }

    public void setEmail(String email){
        txtEmail.sendKeys(email);
    }

    public void setTelephone(String telephone){
        txtTelephone.sendKeys(telephone);
    }

    public void setPassword(String password){
        txtPassword.sendKeys(password);
    }

    public void setPasswordConfirm(String password){
        txtPasswordConfirm.sendKeys(password);
    }

    public void subscribeNewsletter(){
        subNewsletter.click();
    }

    public void unsubscribeNewsletter(){
        unsubNewsletter.click();
    }

    public void checkpolicy(){
        chkPolicy.click();
    }

    public void clickBtnContinue(){
        //sol1
        btnContinue.click();

      /*  //sol2
        btnContinue.submit();

        //sol3
        Actions act=new Actions(driver);
        act.moveToElement(btnContinue).click().perform();

        //sol4
        btnContinue.sendKeys(Keys.RETURN);

        //sol5
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",btnContinue);

        //sol6
        WebDriverWait mywait= new WebDriverWait(driver, Duration.ofSeconds(10));
        mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();

       */
    }

    public String getConfirmationMsg(){
        try {
            return (msgConfirmation.getText());
        }catch (Exception e){
            return (e.getMessage());
        }
    }


}
