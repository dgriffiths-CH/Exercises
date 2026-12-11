package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FractionTest {


	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,2,2",
		"1,2,1,3,5,6",
		"1,3,1,2,5,6"
	})
	void additionTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator) {
		Fraction a = new Fraction(numerator1, denominator1);
		Fraction b = new Fraction(numerator2, denominator2);
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), Fraction.add(a, b).describe());
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), Fraction.add(b, a).describe());
	}

	@ParameterizedTest
	@CsvSource({
		"5,10,1,2",
		"12,100,3,25"
	})
	void reductionTest(int numeratorIn, int denominatorIn, int expectedNumerator, int expectedDenominator) {
		Fraction a = new Fraction(numeratorIn, denominatorIn);
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), a.reduceFraction().describe());
	}

	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,2,2",
		"1,2,1,3,3,2",
	})
	void divisionTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator) {
		Fraction a = new Fraction(numerator1, denominator1);
		Fraction b = new Fraction(numerator2, denominator2);
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), Fraction.divide(a, b).describe());
	}

	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,0,2",
		"1,2,1,3,-1,6",
		"1,3,1,2,1,6"
	})
	void subtractionTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator) {
		Fraction a = new Fraction(numerator1, denominator1);
		Fraction b = new Fraction(numerator2, denominator2);
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), Fraction.subtract(a, b).describe());
	}

	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,1,4",
		"1,2,1,3,1,6",
		"1,3,1,2,1,6"
	})
	void multiplicationTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator) {
		Fraction a = new Fraction(numerator1, denominator1);
		Fraction b = new Fraction(numerator2, denominator2);
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), Fraction.multiply(a, b).describe());
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), Fraction.multiply(b, a).describe());
	}

	@ParameterizedTest
	@CsvSource({
		"1,2,0.5",
		"100,1000,0.1"
	})
	void toDoubleTest(int numerator, int denominator, double expectedDouble) {
		Fraction a = new Fraction(numerator, denominator);
		assertEquals(expectedDouble, a.toDouble());
	}

	@Test
	void emptyConstructorTest() {
		Fraction a = new Fraction();
		assertEquals(new Fraction(1, 1).describe(), a.describe());
	}

	@Test
	void numeratorConstructorTest() {
		Fraction a = new Fraction(10);
		assertEquals(new Fraction(10, 1).describe(), a.describe());
	}

	@ParameterizedTest
	@CsvSource({
		"0.5,1,2",
		"0.3,3,10"
	})
	void doubleConstructorTest(double in, int expectedNumerator, int expectedDenominator) {
		Fraction a = new Fraction(in);
		assertEquals(new Fraction(expectedNumerator, expectedDenominator).describe(), a.describe());
	}
}
