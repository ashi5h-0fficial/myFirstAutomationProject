package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import utility_methods.UtilityMethods;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test
	public void verifyAccountRegistration() {
		logger.info("***** Starting TC001_AccountRegistrationTest ***** ");
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info(" Clicked on My account link");

		hp.clickRegister();
		logger.info(" Clicked on Regisiter link");

		AccountRegistrationPage ar = new AccountRegistrationPage(driver);
//		ar.setFirstName("Ashish");
//		ar.setLastName("Soni");
//		ar.setEmail("aryaashish745@gmail.com");
//		ar.setPhone("9076997047");
//		ar.setPassword("Aryaanshu745@");
//		ar.setConfirmPws("Aryaanshu745@");

		logger.info("Providing customer details...");
		ar.setFirstName(UtilityMethods.radomNames());
		ar.setLastName(UtilityMethods.radomNames());
		ar.setEmail(UtilityMethods.random_Emails());
		ar.setPhone(UtilityMethods.random_numbers_10DigitString());
		String pass = UtilityMethods.random_password_10Chars();
		ar.setPassword(pass);
		ar.setConfirmPws(pass);
		ar.policyCheck();
		ar.login();

		// Validation
		logger.info("Validating expected message..");
		String confMsg = ar.getConfirmation();
		if (confMsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		} else {
			logger.info("Validation failed..");
			Assert.assertTrue(false);
			Assert.fail();

		}
		logger.info("***** Finished TC001_AccountRegistrationTest ***** ");

	}
}
