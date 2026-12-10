package uk.gov.ch.training;

import java.util.ArrayList;

public class EasterSundayCalculator {
	public static ArrayList<Integer> CalculateEasterSunday(int year) {
		if(year > 2999 || year < 1582){
			throw new IllegalArgumentException("Year must be between 1582 and 1999");
		}
		ArrayList<Integer> date = new ArrayList<>();
		int a = year%19;
		double b = Math.floor((double) year /100);
		int c = year%100;
		int d = (int)Math.floor(b/4);
		int e = (int) (b%4);
		double f = Math.floor((b+8)/25);
		double g = Math.floor((b-f + 1)/3);
		int h = (int)((19*a)+b-d-g+15)%30;
		double s = Math.floor((double) c /4);
		int k = c%4;
		int q = (int)(32 +(2*e) + (2*s) - h - k)%7;
		double m = Math.floor((double) (a + (11 * h) + (22 * q)) /451);
		int month = (int)Math.floor((h+q - (7*m) + 114)/31);
		int day = (int)((h+q - (7*m) + 114)%31)+1;
		date.add(day);
		date.add(month);
		date.add(year);
		return date;
	}

}
