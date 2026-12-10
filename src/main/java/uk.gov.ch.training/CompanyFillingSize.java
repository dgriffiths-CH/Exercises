package uk.gov.ch.training;

public enum CompanyFillingSize {
	MICRO(0,10,0,999999,0,499999),
	SMALL(11, 50,1000000,14999999,500000,7500000),
	MEDIUM(51,250,15000000,54000000,7500000,27000000),
	LARGE(251,Integer.MAX_VALUE,5400000,Integer.MAX_VALUE,2700000,Integer.MAX_VALUE);
	private final int employeeLowerBound;
	private final int employeeUpperBound;
	private final int annualTurnoverUpperBound;
	private final int annualTurnoverLowerBound;
	private final int balanceSheetUpperBound;
	private final int balanceSheetLowerBound;


	CompanyFillingSize(int employeeLowerBound, int employeeUpperBound,
					   int annualTurnoverLowerBound, int annualTurnoverUpperBound,
					   int balanceSheetLowerBound, int balanceSheetUpperBound) {
		this.employeeLowerBound = employeeLowerBound;
		this.employeeUpperBound = employeeUpperBound;
		this.annualTurnoverUpperBound = annualTurnoverUpperBound;
		this.annualTurnoverLowerBound = annualTurnoverLowerBound;
		this.balanceSheetUpperBound = balanceSheetUpperBound;
		this.balanceSheetLowerBound = balanceSheetLowerBound;
	}

	public boolean Compare(int employee, double annualTurnover, double balanceSheet) {
		if (employee > employeeUpperBound || annualTurnover > annualTurnoverUpperBound || balanceSheet > balanceSheetUpperBound) {
			return false;
		}
		return employee >= employeeLowerBound || !(annualTurnover < annualTurnoverLowerBound) || !(balanceSheet < balanceSheetLowerBound);
	}
}
