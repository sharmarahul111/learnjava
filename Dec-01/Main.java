import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your name:");
		String name = scan.nextLine();
		System.out.println("Your name is " + name);

		// age
		System.out.println("Enter your age:");
		int age = scan.nextInt();
		System.out.println("You are " + age + " years old.");

		// email
		System.out.println("Enter your email:");
		scan.nextLine();
		String email = scan.nextLine();
		System.out.println("Your email is "+ email);
		scan.close();
	}
}
