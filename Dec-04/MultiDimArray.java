import java.util.Arrays;

public class MultiDimArray {
	public static void main(String[] args) {
		// int[][] nums = new int[3][3];
		int[][] nums2 = {
			{1,2,3},
			{4,5,6},
			{7,8,9}
		};
		for(int[] num: nums2){
			System.out.println(Arrays.toString(num));
		}
		for(int[] num: nums2){
			for(int n: num){
				System.out.print(n+"\t");
			}
			System.out.println();
		}
	}
}
