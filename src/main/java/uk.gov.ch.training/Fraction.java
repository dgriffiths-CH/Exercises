package uk.gov.ch.training;

public class Fraction {

	public int numerator;
	public int denominator;
	public int gcd;

	public Fraction(int numerator, int denominator) {
		this.numerator = numerator;
		this.denominator = denominator;
		this.gcd = calculateGreatestCommonDivisor(this.denominator, this.numerator);
	}

	public Fraction(int numerator) {
		this(numerator, 1);
	}

	public Fraction() {
		this(1, 1);
	}

	public Fraction(double in) {
		this(doubleReducer(in).numerator, doubleReducer(in).denominator);
	}

	private static Fraction doubleReducer(double in) {
		int denominator = getDoubleDenominator(in);
		int numerator = getDoubleNumerator(in);
		return new Fraction(numerator, denominator).reduceFraction();
	}

	private static int getDoubleDenominator(double in) {
		String s = String.valueOf(in);
		int decimalDigits = s.length() - 1 - s.indexOf('.');
		int denominator = 1;
		for (int i = 0; i < decimalDigits; i++) {
			denominator *= 10;
		}
		return denominator;
	}

	private static int getDoubleNumerator(double in) {
		String s = String.valueOf(in);
		int decimalDigits = s.length() - 1 - s.indexOf('.');
		for (int i = 0; i < decimalDigits; i++) {
			in *= 10;
		}
		return (int) Math.round(in);
	}


	public double toDouble() {
		Fraction reduced = reduceFraction();
		return (double) reduced.numerator / reduced.denominator;
	}

	public String describe() {
		return numerator + "/" + denominator;
	}


	public Fraction reduceFraction() {
		return new Fraction(this.numerator / this.gcd, this.denominator / this.gcd);
	}

	public static int calculateGreatestCommonDivisor(int larger, int smaller) {
		do {
			if (smaller == 0) {
				return larger;
			}
			int remainder = larger % smaller;
			larger = smaller;
			smaller = remainder;
		} while (smaller != 0);
		return larger;
	}

	public static int lowestCommonMultiple(int larger, int smaller) {
		int gcd = calculateGreatestCommonDivisor(larger, smaller);
		return (larger / gcd) * smaller;
	}

	public static Fraction add(Fraction fraction1, Fraction fraction2) {
		if (fraction1.denominator == fraction2.denominator) {
			int returnNumerator = fraction1.numerator + fraction2.numerator;
			return new Fraction(returnNumerator, fraction2.denominator);
		} else {
			int lcm;
			if (fraction2.denominator > fraction1.denominator) {
				lcm = lowestCommonMultiple(fraction2.denominator, fraction1.denominator);
			} else {
				lcm = lowestCommonMultiple(fraction1.denominator, fraction2.denominator);
			}
			int objectLcmDiv = lcm / fraction2.denominator;
			int inputLcmDiv = lcm / fraction1.denominator;
			int objectFinalNumerator = fraction2.numerator * objectLcmDiv;
			int inputFinalNumerator = fraction1.numerator * inputLcmDiv;
			int returnNumerator = objectFinalNumerator + inputFinalNumerator;
			return new Fraction(returnNumerator, lcm);
		}

	}

	public static Fraction multiply(Fraction fraction1, Fraction fraction2) {
		int returnNumerator = fraction1.numerator * fraction2.numerator;
		int returnDenominator = fraction1.denominator * fraction2.denominator;
		return new Fraction(returnNumerator, returnDenominator);
	}

	public static Fraction subtract(Fraction fraction1, Fraction fraction2) {
		if (fraction1.denominator == fraction2.denominator) {
			int returnNumerator = fraction1.numerator - fraction2.numerator;
			return new Fraction(returnNumerator, fraction2.denominator);
		} else {
			int lcm;
			if (fraction2.denominator > fraction1.denominator) {
				lcm = lowestCommonMultiple(fraction2.denominator, fraction1.denominator);
			} else {
				lcm = lowestCommonMultiple(fraction1.denominator, fraction2.denominator);
			}
			int objectLcmDiv = lcm / fraction2.denominator;
			int inputLcmDiv = lcm / fraction1.denominator;
			int objectFinalNumerator = fraction2.numerator * objectLcmDiv;
			int inputFinalNumerator = fraction1.numerator * inputLcmDiv;
			int returnNumerator = objectFinalNumerator - inputFinalNumerator;
			return new Fraction(returnNumerator, lcm);
		}
	}

	public static Fraction divide(Fraction fraction1, Fraction fraction2) {
		Fraction flippedDivisor = new Fraction(fraction2.denominator, fraction2.numerator);
		return multiply(fraction1, flippedDivisor);
	}


}
