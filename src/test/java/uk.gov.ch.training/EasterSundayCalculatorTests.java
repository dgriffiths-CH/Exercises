package uk.gov.ch.training;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class EasterSundayCalculatorTests {

	@ParameterizedTest
	@CsvSource({
		"16,4,2017",
		"22,4,1973",
		"9,4,2023",
		"26,3,1978",
		"21,4,2019",
		"12,4,1789",
		"1,4,2040",
		"31,3,1861"
	})
	void testEasterSundayCalculator(int day, int month, int year) {
		ArrayList<Integer> expected = new ArrayList<>();
		expected.add(day);
		expected.add(month);
		expected.add(year);
		assertEquals(expected,EasterSundayCalculator.CalculateEasterSunday(year));
	}

	@ParameterizedTest
	@ValueSource(ints = {1581,300,0,-2017, Integer.MIN_VALUE,Integer.MAX_VALUE})
	void shouldThrowIllegalArgumentException(int year) {
		if(year > 2999 || year < 1582){
			assertThrows(IllegalArgumentException.class, ()->EasterSundayCalculator.CalculateEasterSunday(year));
		}else{
			assertDoesNotThrow(() -> EasterSundayCalculator.CalculateEasterSunday(year));
		}

	}
}
