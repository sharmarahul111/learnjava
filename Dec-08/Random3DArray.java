import java.util.Arrays;
import java.util.Random;
public class Random3DArray {
	public static void main(String[] args) {
		int[][][] arr = new int[1][1][1];
		Random r = new Random();
		for(int i=0;i<arr.length;i++){
			for (int j = 0; j < arr[i].length; j++) {
				for (int k = 0; k < arr[i][j].length; k++) {
					arr[i][j][k] = r.nextInt(100);
				}
			}
		}
		for(int i=0;i<arr.length;i++){
			for (int j = 0; j < arr[i].length; j++) {
				System.out.println(Arrays.toString(arr[i][j]));
			}
			System.out.println();
		}
	}
}
