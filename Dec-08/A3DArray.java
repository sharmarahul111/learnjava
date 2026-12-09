import java.util.Arrays;
public class A3DArray {
	public static void main(String[] args) {
		int[][][] arr = {
			{
				{5,6,7},
				{1,2,3},
				{5,4,7}
			},
			{
				{6,8,9},
				{1,2,3},
				{5,4,7}
			},
			{
				{5,6,7},
				{1,2,3},
				{1,2,3}
			}
		};
		for(int i=0;i<arr.length;i++){
			for (int j = 0; j < arr[i].length; j++) {
				System.out.println(Arrays.toString(arr[i][j]));
			}
			System.out.println();
		}
	}
}
