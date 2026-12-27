package sort;


public class BubbleSort {
	
	static int swapcount=0;
	public static void swap(int[] nums,int i, int j) {
		int temp = nums[i];
		nums[i] = nums[j];
		nums[j] = temp;
		swapcount++;
	}
	
	public static void main(String args[]) {
		int[] nums = {2,4,3,1,8,7};
		
		for(int i=0;i<nums.length-1;i++) {
			for(int j=0;j<nums.length-1-i;j++) {
				if(nums[j]>nums[j+1]) {
					swap(nums,j,j+1);
				}
			}
		}
		
		System.out.println("after sorting");
		for(int i:nums) {
			System.out.print(i+" ");
		}
		
		System.out.println("\nSwapping occured :"+swapcount);
	}

}
