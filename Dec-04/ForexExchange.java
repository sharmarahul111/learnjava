import java.util.Scanner;

public class ForexExchange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter input in NPR: ");
		float amount = sc.nextFloat();
		System.out.println("USD, INR, AUD");
		System.out.print("Enter value you want to convert: ");
		String currency = sc.next().trim();
		switch (currency) {
			case "USD":
				System.out.println("Your amount in USD is "+(148.94*amount));
				break;
			case "AUD":
				System.out.println("Your amount in AUD is "+(97.79*amount));
				break;
			case "INR":
				System.out.println("Your amount in INR is "+(1.6*amount));
				break;
			default:
				System.out.println("Currency not available");
				break;
		}
		sc.close();
	}
}
