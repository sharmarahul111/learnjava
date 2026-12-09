import java.util.Scanner;
public class PrintMyName {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter name: ");
		String name = sc.nextLine();
		String g = greet(name);
		System.out.println(g);
		sc.close();
	}
	public static String greet(String name){
		return "Hello "+name+", How are you?";
	}
}
