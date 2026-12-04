// import java.util.Arrays;

public class CopyArray {
	public static void main(String[] args) {
		/*
		In java, assignment operator (=) doesn't copy array or objects
		- it copis the reference

		when we do int[] copyNums = nums;
		it is not copying array, it is creating another label pointing to the same data
		*/
		int[] nums = {12, 13, 14, 15};
		int[] copyNums = nums;
		System.out.println(nums[0]);
		System.out.println(copyNums[0]);
		nums[0] = 100;
		System.out.println(nums[0]);
		System.out.println(copyNums[0]);

		// create completely new array
		// int[] copy1Nums = nums.clone();
		// int[] copy2Nums = Arrays.copyOf(nums, nums.length);
		// in exams show new memory block created

		// for(int num: nums){
		// 	System.out.println(num);
		// }
	}
}
