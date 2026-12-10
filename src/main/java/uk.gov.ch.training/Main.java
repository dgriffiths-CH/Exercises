package uk.gov.ch.training;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		int year;
		Scanner in = new Scanner(System.in);

		do {
			System.out.println("Please Enter a year between 1582 and 2999 (inclusive)");
			year = Integer.parseInt(in.nextLine());
		} while (year < 1582 || year > 2999);

		ArrayList<Integer> answerArray = EasterSundayCalculator.CalculateEasterSunday(year);
		String answerString = EasterSundayCalculator.arrayToString(answerArray);

		System.out.println(answerString);

	}
}
