import java.util.Scanner;

public class CafeSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean loop = true;
		int[] quantities = {0,0,0,0};
		int[] prices = {2,5,2,4};
		String[] items = {"Coffee", "Momo", "Tea", "Sandwitch"};

		do {
			System.out.println("------ Menu -------");
			for(int i=0;i<items.length;i++){
				System.out.println((i+1)+". "+items[i]+" ($"+prices[i]+")");
			}

			System.out.println("\nEnter your order:");
			int order = sc.nextInt()-1;
			int price;
			int quantity;
			sc.nextLine();
			
			System.out.println("Enter no. of "+items[order]+":");
			price = prices[order];

			quantity = sc.nextInt();
			quantities[order] += quantity;
			System.out.println("Total sales = "+price+" * "+quantity+" = $"+(price*quantity));
			System.out.println("Would you like to order next? yes/no");
			sc.nextLine();
			String choice = sc.next().trim();
			loop = choice.equals("yes")?true:false;
		} while (loop);

		System.out.println("Item\tQuantity\tPrice");
		for(int i=0;i<items.length;i++){
			if (quantities[i]!=0) {
				System.out.println(items[i]+"\t"+quantities[i]+"\t\t$"+(prices[i]*quantities[i]));
			}
		}


		sc.close();
	}
}
