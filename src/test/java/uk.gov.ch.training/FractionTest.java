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
	void additionTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator){
		Fraction a = new Fraction(numerator1,denominator1);
		Fraction b = new Fraction(numerator2,denominator2);
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),Fraction.add(a,b).renderFraction());
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),Fraction.add(b,a).renderFraction());
	}

	@ParameterizedTest
	@CsvSource({
		"5,10,1,2",
		"12,100,3,25"
	})
	void reductionTest(int numeratorIn, int denominatorIn, int expectedNumerator, int expectedDenominator){
		Fraction a = new Fraction(numeratorIn,denominatorIn);
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),a.reduceFraction().renderFraction());
	}

	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,2,2",
		"1,2,1,3,3,2",
	})
	void divisionTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator){
		Fraction a = new Fraction(numerator1,denominator1);
		Fraction b = new Fraction(numerator2,denominator2);
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),Fraction.divide(a,b).renderFraction());
	}
	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,0,2",
		"1,2,1,3,-1,6",
		"1,3,1,2,1,6"
	})
	void subtractionTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator){
		Fraction a = new Fraction(numerator1,denominator1);
		Fraction b = new Fraction(numerator2,denominator2);
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),Fraction.subtract(a,b).renderFraction());
	}
	@ParameterizedTest
	@CsvSource({
		"1,2,1,2,1,4",
		"1,2,1,3,1,6",
		"1,3,1,2,1,6"
	})
	void multiplicationTest(int numerator1, int denominator1, int numerator2, int denominator2, int expectedNumerator, int expectedDenominator){
		Fraction a = new Fraction(numerator1,denominator1);
		Fraction b = new Fraction(numerator2,denominator2);
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),Fraction.multiply(a,b).renderFraction());
		assertEquals(new Fraction(expectedNumerator,expectedDenominator).renderFraction(),Fraction.multiply(b,a).renderFraction());
	}

}
