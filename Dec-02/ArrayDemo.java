import java.util.Arrays;

public class ArrayDemo {
	public static void main(String[] args) {
		int[] scores = {11, 22, 35, 70};
		// System.out.println(scores[4]);
		// for(int score: scores){
		// 	System.out.println(score);
		// }

		System.out.println(Arrays.toString(scores));
		System.out.println(scores.length);
		System.out.println("First and last: "+scores[0]+" and "+scores[scores.length-1]);
		int sum = 0;
		int min=scores[0];
		int max=scores[0];
		for(int score: scores){
			sum+= score;
			if (min>score) min=score;
			if (max<score) max=score;
		}
		System.out.println("Sum = "+ sum);
		System.out.println("Average = "+ sum/scores.length);
		System.out.println("Min = "+ min);
		System.out.println("Max = "+ max);

	}
}
