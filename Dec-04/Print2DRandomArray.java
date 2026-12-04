import java.util.Arrays;
import java.util.Random;

public class Print2DRandomArray {
	public static void main(String[] args) {
		Random random = new Random();
		int[][] arr = new int[4][4];
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				arr[i][j] = random.nextInt(100);
			}
		}
		
		for(int[] a : arr){
			System.out.println(Arrays.toString(a));
		}
	}
}
