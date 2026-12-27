package sort;

public class BubbleSort2 {
	public static void main(String args[]) {
		int[] nums = {2, 4, 3, 1, 8, 7};

		for (int i = 0; i < nums.length - 1; i++) {

		    boolean swapped = false;

		    for (int j = 0; j < nums.length - 1 - i; j++) {
		        if (nums[j] > nums[j + 1]) {
		            int temp = nums[j];
		            nums[j] = nums[j + 1];
		            nums[j + 1] = temp;
		            swapped = true;
		        }
		    }

		    if (!swapped) {
		        break;
		    }
		}

		for (int num : nums) {
		    System.out.print(num + " ");
		}
	}
}
