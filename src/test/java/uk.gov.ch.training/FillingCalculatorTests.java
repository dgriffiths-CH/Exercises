package uk.gov.ch.training;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FillingCalculatorTests {


	@ParameterizedTest
	@CsvSource({
		"0,0,0",
		"999999,499999,10",
	})
	public void microCompanyTest(double AnnualTurnover, double BalanceSheet, int Employees) {

		CompanyFillingSize companyFillingSize = CompanyFillingSizeCalculator.getCompanyFillingSize(AnnualTurnover, BalanceSheet, Employees);
		assertEquals(CompanyFillingSize.MICRO, companyFillingSize);
	}

	@ParameterizedTest
	@CsvSource({
		"1000000,500000,11",
		"14999999, 7500000,50",
	})
	public void SmallCompanyTest(double AnnualTurnover, double BalanceSheet, int Employees) {
		CompanyFillingSize companyFillingSize = CompanyFillingSizeCalculator.getCompanyFillingSize(AnnualTurnover, BalanceSheet, Employees);
		assertEquals(CompanyFillingSize.SMALL, companyFillingSize);
	}

	@ParameterizedTest
	@CsvSource({
		"15000000,7500000,51",
		"54000000, 27000000,250",
	})
	public void mediumCompanyTest(double AnnualTurnover, double BalanceSheet, int Employees) {
		CompanyFillingSize companyFillingSize = CompanyFillingSizeCalculator.getCompanyFillingSize(AnnualTurnover, BalanceSheet, Employees);
		assertEquals(CompanyFillingSize.MEDIUM, companyFillingSize);
	}

	@ParameterizedTest
	@CsvSource({
		"1000000,500000,251",
		"2147483647, 2147483647,2147483647",
	})
	public void largeCompanyTest(double AnnualTurnover, double BalanceSheet, int Employees) {
		CompanyFillingSize companyFillingSize = CompanyFillingSizeCalculator.getCompanyFillingSize(AnnualTurnover, BalanceSheet, Employees);
		assertEquals(CompanyFillingSize.LARGE, companyFillingSize);
	}

	@ParameterizedTest
	@CsvSource({
		"-1,1,1",
		"1,1,-1",
		"1,-1,1",
		"-1,-1,-1"
	})
	void negativeNumbersShouldThrowIllegalArgumentException(double AnnualTurnover, double BalanceSheet, int Employees) {
		assertThrows(IllegalArgumentException.class, () -> CompanyFillingSizeCalculator.getCompanyFillingSize(AnnualTurnover, BalanceSheet, Employees));
	}
}
