import java.util.Scanner;

public class GradeCalculator {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your mark:");
		int n = scan.nextInt();
		System.out.println("Your grade is");
		if (n<40) {
			System.out.println("D");
		} else if(n<60) {
			System.out.println("C");
		} else if(n<80) {
			System.out.println("B");
		} else {
			System.out.println("A");
		}
		scan.close();
	}
}
