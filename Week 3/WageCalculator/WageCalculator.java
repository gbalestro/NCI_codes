//fix the code by figuring out what should be in the **** sections
public class WageCalculator{
	//vars
	private double weeklyHours;
	private double hourlyWage;
	private double monthlyWage;
	private double yearlyWage;
	
	//set
	public void setWeeklyHours(double weeklyHours){
		this.weeklyHours=weeklyHours;
	}
	public void setMonthlyWage(double monthlyWage){
		this.monthlyWage=monthlyWage;
	}
	//compute
	public void computeHourlyWage(){
		hourlyWage=monthlyWage/(weeklyHours*4);
	}
	public void computeYearlyWage(){
		yearlyWage=monthlyWage*12;
	}
	//get
	public double getHourlyWage(){
		return hourlyWage;
	}
	public double getYearlyWage(){
		return yearlyWage;
	}
}