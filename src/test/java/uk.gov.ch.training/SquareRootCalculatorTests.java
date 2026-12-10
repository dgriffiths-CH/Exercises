package uk.gov.ch.training;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class SquareRootCalculatorTests {


	@ParameterizedTest
	@CsvSource({
		"16,4",
		"1,1",
		"0,0",
		"2147483647, 46340.95001485686"
	})
	void SquareRootCalculatorTest(int input, double expected){

		assertEquals(expected, SquareRootCalculator.calculateSquareRoot(input), 1e-9);
	}
	@ParameterizedTest
	@ValueSource(ints = {-1, Integer.MIN_VALUE, 0,1, 2})
	void ShouldThrowIllegalArgumentException_WhenInputIsNegative(int input){

		if(input < 0){
			assertThrows(IllegalArgumentException.class,()-> SquareRootCalculator.calculateSquareRoot(input));
		} else{
			assertDoesNotThrow(() -> SquareRootCalculator.calculateSquareRoot(input));
		}

	}
}
