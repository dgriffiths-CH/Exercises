package uk.gov.ch.training;

public class SquareRootCalculator {

	public static double calculateSquareRoot(int input) {


		if(input < 0){
			throw new IllegalArgumentException("Input must be greater than zero");
		}
		if(input == 0){
			return 0;
		}
		if(input == 1){
			return 1;
		}
		double estimate = 1;
		do{
			estimate = EstimateSquareRoot(estimate, input);
		} while(!ClosenessCheck(estimate, input));

		return estimate;
	}

	public static double EstimateSquareRoot(double estimateIn, int originalInput){
		return (estimateIn + (originalInput/estimateIn))/2;
	}

	public static boolean ClosenessCheck(double estimateIn, int originalInput){

		double closeValue = Math.abs(originalInput - estimateIn * estimateIn)/originalInput;

		return closeValue < 1e-9;
	}
}
