package _01_double._2_test_scores;
import javax.swing.JOptionPane;;
public class test {
	public static void main(String[] args) {
		String grade=JOptionPane.showInputDialog("What was the numerical quantity of points out of the denominator of 100 that you have obtained in your last assessment of your competence?");
		double marks=Double.parseDouble(grade);
		
		System.out.println(marks);
	
	
		
	
	}
}
