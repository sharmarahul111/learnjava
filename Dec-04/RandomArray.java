import java.util.Random;
import java.util.Scanner;

public class RandomArray {
	public static void main(String[] args) {
		Random random = new Random();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int size = sc.nextInt();
		int[] arr = new int[size];
		for(int i=0;i<size;i++) arr[i] = random.nextInt(100);

		for(int a : arr){
			System.out.print(a +"\t");
		}
		sc.close();
	}
}
