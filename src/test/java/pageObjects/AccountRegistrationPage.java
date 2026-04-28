package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	WebDriver driver;

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

//Locators
	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement firstName;
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement lastName;
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement email;
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement telePhone;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement password;
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement confirmPassword;
	@FindBy(xpath = "//input[@name='agree']")
	WebElement checkPolicy;
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement loginButton;
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

//Actions
	public void setFirstName(String fname) {
		firstName.sendKeys(fname);
	}

	public void setLastName(String lname) {
		lastName.sendKeys(lname);
	}

	public void setEmail(String userEmail) {
		email.sendKeys(userEmail);
	}

	public void setPhone(String uphone) {
		telePhone.sendKeys(uphone);
	}

	public void setPassword(String pws) {
		password.sendKeys(pws);
	}

	public void setConfirmPws(String cpws) {
		confirmPassword.sendKeys(cpws);
	}

	public void policyCheck() {
		checkPolicy.click();
	}

	public void login() {
		loginButton.click();
	}

	public String getConfirmation() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
	}
}
