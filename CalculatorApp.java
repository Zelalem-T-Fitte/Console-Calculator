package consoleCalculator;
import java.util.Scanner;

public class CalculatorApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("---Simple Java Calclator--");
		System.out.println("Enter the First Number : ");
		double num1 = scanner.nextDouble();
		System.out.println("Enter Operation (+,-,*,/):");
		char operation = scanner.next().charAt(0);
		System.out.print("Enter second number : "); 
		double num2 = scanner.nextDouble();
		
		//Perform the Calculation (Using switch) 
		double result = 0.0; // Initialize the result variable 
		switch (operation) { 
		case '+': 
		result = num1 + num2; 
		break; // Stop the switch after this case is done 
		case '-': 
		result = num1 - num2; 
		break; 
		case '*': 
		result = num1 * num2; 
		break; 
		case '/': 
		// Optional: Add an 'if' check to prevent division by zero 
		if (num2 != 0) { 
		result = num1 / num2; 
		} else { 
		System.out.println("Error: Division by zero is not allowed."); 
		return; // Exit the program if an error occurs 
		} 
		break; 
		default: 
		System.out.println("Error: Invalid operation entered."); 
		return; // Exit the program if the operation is invalid 
		} 
		//Display the result 
        System.out.println("\n--- Result ---"); 
        System.out.println(num1 + " " + operation + " " + num2 + " = " + result); 
 
        scanner.close(); 
	}

}
