
import java.util.Scanner;

public class Calculator2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int a, b;
		String operation;

		System.out.print("Enter first number: ");
		a = sc.nextInt();

		System.out.print("Enter second number: ");
		b = sc.nextInt();

		System.out.print("Enter operation (add, subtract, multiply, divide): ");
		operation = sc.next();

		switch (operation) {
			case "add":
				System.out.println("Result: " + add(a, b));
				break;

			case "subtract":
				System.out.println("Result: " + subtract(a, b));
				break;

			case "multiply":
				System.out.println("Result: " + multiply(a, b));
				break;

			case "divide":
				if (b != 0) {
					System.out.println("Result: " + divide(a,b));
				} else {
					System.out.println("Cannot divide by zero.");
				}
				break;

			default:
				System.out.println("Invalid operation.");
		}

		sc.close();
	}
	public static int add(int a, int b){
		return a+b;
	}
	public static int subtract(int a, int b){
		return a-b;
	}
	public static int multiply(int a, int b){
		return a*b;
	}
	public static int divide(int a, int b){
		return a/b;
	}
}