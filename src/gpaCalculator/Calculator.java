/*This class asks the users in enter the amount of courses they want to enter, their letter grade, and course. 
 * The class then calculates the GPA with the information and prints the information using JSwing.
 */
package gpaCalculator;
import java.util.*;
import javax.swing.*; 
public class Calculator {
	public static void main(String[] args) {
		//Create and configuring main window with vertical layout
	   JFrame frame = new JFrame("GPA Caluclator");
	   frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	   frame.setSize(300,300);
	   JPanel panel = new JPanel();
	   panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
		  
	   JLabel promptLabel = new JLabel("Enter the amount of grades that you want to enter:");
	   JTextField inputField = new JTextField(10);
	   JButton submitButton = new JButton("Submit");
	   panel.add(promptLabel);
	   panel.add(inputField);
	   panel.add(submitButton);
	   frame.add(panel);
	   frame.pack();
	   frame.setVisible(true);
	   submitButton.addActionListener(e -> {
    
	   try{
		  int size = Integer.parseInt(inputField.getText());
		  if(size > 0) { 
			HashMap<String,Double> conversionChart = conversionChart();
			ArrayList<StorageValues> values = storeValue(size,conversionChart,frame);
			if(values == null) { // when the user cancels 
				return;
			}
			//calculates GPA
			double totalGrades = getTotalGradePoints(values,conversionChart);
		    double totalCredits = getTotalCredits(values);
		    //displays GPA
			double gpa = getGPA(totalGrades,totalCredits); 
			JLabel gpaLabel = new JLabel(String.format("Your GPA is %.2f", gpa));
			panel.add(gpaLabel);
			frame.pack();
			//asks if the user wants to find another GPA
			int response = JOptionPane.showConfirmDialog(frame, "Do you want to calculate another GPA?","Continue",JOptionPane.YES_NO_OPTION);
			if(response == JOptionPane.YES_OPTION) {
			  inputField.setText("");
			  panel.remove(gpaLabel);
			  frame.revalidate();
			  frame.repaint();
			 }
			else {
			  frame.dispose();
			}   		
	      } 
		  else { 
			JOptionPane.showMessageDialog(frame, "Please enter a valid integer! (No negative values)");
		  }
		}catch(NumberFormatException ex) {
		 JOptionPane.showMessageDialog(frame, "Please enter a valid integer! (such as 1,2...)");
		}	
	  });	 
	}
	//this method asks the user to input each course's letter grade and credits
	public static ArrayList<StorageValues> storeValue(int size, HashMap<String,Double> letterChecker, JFrame frame){ 
		ArrayList<StorageValues> value = new ArrayList<>();
		for(int i = 0; i < size; i++) {
			String letterGrade;
			double creditAmount;
			while(true) { //gets and checks letter grade
			   letterGrade = JOptionPane.showInputDialog(frame, "Enter a letter grade: " + (i + 1) + ":");
			   if(letterGrade == null) {
			      JOptionPane.showMessageDialog(frame, "Returning to main menu..");
			       return null;
			   }
			   letterGrade = letterGrade.toUpperCase();
			  if(letterChecker.containsKey(letterGrade)) {
			     break;
			   }
			  else {
				 JOptionPane.showMessageDialog(frame, "Enter a valid grade: (A+, A, A-,B+, B, B-,C+,C,C-,D,F)");
			     }
			   }
			
		    while(true) { //gets and checks credits
			  String input = JOptionPane.showInputDialog(frame,"Enter the credit value for course: " + (i + 1) + " (1-6 credits allowed)");
			   if(input == null) {
				  JOptionPane.showMessageDialog(frame, "Returning to main menu...");
				   return null;
				}
			   try {
				  creditAmount = Double.parseDouble(input);
				   if(creditAmount >= 1 && creditAmount <= 6) {
					   break;
				    }
				    else {
					   JOptionPane.showMessageDialog(frame,"Please enter a valid credits value: (Between 1-6 credits allowed) ");					     
				     }	  
			    }
			    catch(NumberFormatException ex) {
				   JOptionPane.showMessageDialog(frame,"An error has occured, please try again.");
			    }
			  }
		       // stores each credit and letter grade value
		       value.add(new StorageValues(letterGrade,creditAmount));
		}
		return value;
	}
	// this method maps the letter grade to decimal value
	public static HashMap<String,Double> conversionChart(){
		HashMap<String, Double> conversionChart = new HashMap<>();
		conversionChart.put("A+", 4.0);
		conversionChart.put("A", 4.0);
		conversionChart.put("A-",3.7);
		conversionChart.put("B+",3.3);
		conversionChart.put("B",3.0);
		conversionChart.put("B-",2.7);
		conversionChart.put("C+",2.3);
		conversionChart.put("C",2.0);
		conversionChart.put("C-",1.7);
		conversionChart.put("D",1.0);
		conversionChart.put("F",0.0);
		return conversionChart;
	}
	//this method calculates the total grade points using the converted letter grades and credit values
	public static double getTotalGradePoints(ArrayList<StorageValues> storage, HashMap<String, Double> conversionChart) {
		double totalGrade = 0;
		for(StorageValues store: storage) {
			String gradeLetter = store.getGrades();
			double gradeValue = conversionChart.get(gradeLetter);
			double credits = store.getCredits();
			totalGrade += gradeValue * credits;
		}
		return totalGrade;
	}
	//this method calculates the total credits
	public static double getTotalCredits(ArrayList<StorageValues> storage) {
		double totalCredits = 0;
		for(StorageValues store: storage) {
			double credits = store.getCredits();
			totalCredits += credits;
		}
		return totalCredits;
	}
	//this methods calculates GPA
	public static double getGPA(double totalGrades, double totalCredits) {
		double gpa = (totalGrades)/ totalCredits;
		return gpa;
	}
}
