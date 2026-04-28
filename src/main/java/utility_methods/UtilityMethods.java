package utility_methods;

import java.util.Random;

public class UtilityMethods {
	// Generate Random number of 10 digits
	public static long random_numbers_10Digit() {
		long number10digit = (long) (Math.random() * 9000000000L) + 1000000000L;
		return number10digit;
	}

	public static String random_numbers_10DigitString() {
		long number10digit = (long) (Math.random() * 9000000000L) + 1000000000L;
		String str = String.valueOf(number10digit);
		return str;
	}

	// Generate Random password of lenth 10
	public static String random_password_10Chars() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();

		String password = "";

		for (int i = 0; i < 10; i++) {
			int index = random.nextInt(chars.length());
			password += chars.charAt(index);
		}
		return password;
	}

	// Generate random emails
	public static String random_Emails() {
		String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		String username = "";

		for (int i = 0; i < 8; i++) {
			int index = random.nextInt(chars.length());
			username = username + chars.charAt(index);
		}

		return username + "@gmail.com";
	}

	// Generate random firstName
	public static String radomNames() {
		String chars = "abcdefghijklmnopqrstuvwxyz";
		Random rm = new Random();
		String fname = "";
		for (int i = 0; i < 8; i++) {
			int index = rm.nextInt(chars.length());
			fname = fname + chars.charAt(index);
		}
		return fname;
	}
}
