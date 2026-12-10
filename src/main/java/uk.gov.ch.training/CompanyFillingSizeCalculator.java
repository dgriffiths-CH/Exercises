package uk.gov.ch.training;

public class CompanyFillingSizeCalculator {

	public static CompanyFillingSize getCompanyFillingSize(double AnnualTurnover,double BalanceSheet, int Employees) {

		if(AnnualTurnover < 0 || BalanceSheet < 0 || Employees < 0) {
			throw new IllegalArgumentException("Negative Numbers are not allowed");
		}

		if(CompanyFillingSize.MICRO.Compare(Employees,(int)AnnualTurnover,(int)BalanceSheet)){
			return CompanyFillingSize.MICRO;
		}
		if(CompanyFillingSize.SMALL.Compare(Employees,(int)AnnualTurnover,(int)BalanceSheet)){
			return CompanyFillingSize.SMALL;
		}
		if(CompanyFillingSize.MEDIUM.Compare(Employees,(int)AnnualTurnover,(int)BalanceSheet)){
			return CompanyFillingSize.MEDIUM;
		}
		if(CompanyFillingSize.LARGE.Compare(Employees,(int)AnnualTurnover,(int)BalanceSheet)){
			return CompanyFillingSize.LARGE;
		}
		return CompanyFillingSize.LARGE;
	}

}
