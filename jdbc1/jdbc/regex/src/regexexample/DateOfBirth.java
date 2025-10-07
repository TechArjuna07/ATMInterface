package regexexample;

import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class DateOfBirth {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter your DOB : ");
		String dob = scanner.next();
		String[] arr = dob.split("/");
		String day = arr[0];
		String month = arr[1];
		String year = arr[2];

		if (isDay(day) && isMonth(month) && isYear(year)) {
			System.out.println(dob + " is valid");
		} else {
			System.out.println(dob + " is invalid");
		}

	}

	private static boolean isDay(String day) {

		if (Pattern.matches(("[0-3]{1}[0-9]{1}"), day) && !(day.equals("00"))) {
			if (day.charAt(0) != '0') {
				int day1 = Integer.parseInt(day);
				if (day1 <= 31)
					return true;
				else
					return false;
			}
		}
		return false;
	}

	private static boolean isYear(String year) {
		return true;
	}

	private static boolean isMonth(String month) {
		return true;
	}
}
