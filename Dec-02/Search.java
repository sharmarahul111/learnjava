import java.util.Scanner;

public class Search {
    public static void main(String[] args) {
        int[] nums = {10, 12, 17, 19, 21};
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number to search: ");
        int x = sc.nextInt();

        int idx = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == x) {
                idx = i;
                break;
            }
        }

        if (idx != -1) {
            System.out.println("index of " + x + " is " + idx);
        } else {
            System.out.println("Not found");
        }
		sc.close();
    }
}