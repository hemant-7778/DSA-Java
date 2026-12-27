package sort;

public class SelectionSort {
	

	    public static void main(String[] args) {

	        int[] nums = {64, 25, 12, 22, 11, 90, 34, 56, 78, 10};

	        for (int i = 0; i < nums.length - 1; i++) {
	           
	            int minIndex = i;

	            for (int j = i + 1; j < nums.length; j++) {
	                if (nums[j] < nums[minIndex]) {
	                    minIndex = j;
	                }
	            }

	            int temp = nums[i];
	            nums[i] = nums[minIndex];
	            nums[minIndex] = temp;
	        }

	        System.out.println("After Sorting:");
	        for (int num : nums) {
	            System.out.print(num + " ");
	        }
	    }
	
}
