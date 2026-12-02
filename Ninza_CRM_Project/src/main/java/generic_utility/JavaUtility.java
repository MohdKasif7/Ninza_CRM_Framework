package generic_utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JavaUtility {

	public static int generateRandomNumber() {

		double ranDouble = Math.random();
		double random = ranDouble * 1000;
		int ran = (int) random;

		return ran;
	}

	public static String getCurrentDateTime() {
		String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss_ddMMMyyyy"));
		return date;

	}

	public static String getcurrentTime() {
		String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss_ddMMMyyyy"));
		return date;
	}

}
