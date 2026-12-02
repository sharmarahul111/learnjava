import java.util.Scanner;

public class Week {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter day in number:");
		int n = scan.nextInt();
		System.out.println("Day is");
		switch (n) {
			case 1:
				System.out.println("Sunday");
				break;
			case 2:
				System.out.println("Monday");
				break;
			case 3:
				System.out.println("Tuesday");
				break;
			case 4:
				System.out.println("Wednesday");
				break;
			case 5:
				System.out.println("Thursday");
				break;
			case 6:
				System.out.println("Friday");
				break;
			case 7:
				System.out.println("Saturday");
				break;
			default:
				System.out.println("Invalid day");
		}
		scan.close();
	}
}
