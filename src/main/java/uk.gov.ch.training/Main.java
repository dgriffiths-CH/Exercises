package uk.gov.ch.training;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);

		do {
			EasterCalculatorInput(in);
		} while(WouldYouLikeToGoAgain(in));

		in.close();
	}

	public static void EasterCalculatorInput(Scanner input){
		int year;
		do {
			System.out.println("Please Enter a year between 1582 and 2999 (inclusive)");
			year = Integer.parseInt(input.nextLine());
		} while (year < 1582 || year > 2999);

		ArrayList<Integer> answerArray = EasterSundayCalculator.CalculateEasterSunday(year);
		String answerString = EasterSundayCalculator.arrayToString(answerArray);

		System.out.println(answerString);
	}

	public static boolean WouldYouLikeToGoAgain(Scanner input){
			boolean validAnswer = false;
			boolean choiceBool = false;
			do {
				System.out.println("Would you like to choose another year? (Y/N)");
				String choice = input.nextLine();
				if (choice.equalsIgnoreCase("Y")) {
					choiceBool = true;
					validAnswer = true;
				} else if (choice.equalsIgnoreCase("N")) {
					validAnswer = true;
				} else{
					System.out.println("Invalid choice. Try again.");
				}
			}while(!validAnswer);
			return choiceBool;
	}
}
