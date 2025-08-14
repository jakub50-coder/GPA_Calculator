//This class stores each course's letter grade and credits.
package gpaCalculator;

public class StorageValues {
	String letterGrades;
	double credits;
	public StorageValues(String letterGrades, double credits) {
		this.letterGrades = letterGrades;
		this.credits = credits;
	}
	public String getGrades() {
		return letterGrades;
	}
	public double getCredits() {
		return credits;
	}
}
