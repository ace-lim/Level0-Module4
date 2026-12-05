package _01_double._1_change_calculator;

import javax.swing.JOptionPane;

/*
 * I have a pocket full of change. I hate doing math. Make me a program that
 * will calculate how much money I have without me having to use my brain.
 */

public class ChangeCalculator {

	public static void main(String[] args) {

		// Ask the user how many nickels they have
		String nickel=JOptionPane.showInputDialog("yo how many nickels you got");
		// Convert their answer to an int.   Hint: Integer.parseInt()  
		int nickle=Integer.parseInt(nickel);
		// Ask the user how many dimes they have, and convert their answer
		String dime=JOptionPane.showInputDialog("yo how many dimes you got");
		// Ask the user how many quarters they have, and convert their answer
		int daim=Integer.parseInt(dime);
		// Calculate how much money the user has.  Hint: Use a double variable 
		double money = nickle*0.05+daim*0.1;
		// Tell the user how much money they have in dollars and cents format (e.g. $6.75)
		JOptionPane.showMessageDialog(null, "You have "+money+" dollars brokie homeless individual devoid of a future, a loving family, a proper burial, friends, decent food, and happiness due to your chronic disability to obtain money in an effective manner.");
	}
}

