package harsh1;

import java.util.Arrays;

public class Duplicates {
	public static  void main(String[] args) {
		int[] nums= {1,1,2,2,3,3,4,4};
		int slow=0;
		int val=3;
		
		for(int fast=0;fast<nums.length;fast++) {
			if(nums[fast]!=val) {
				nums[slow]=nums[fast];
				slow++;
			}
			
		}
		
		System.out.println("Duplicates Array:"+Arrays.toString(nums));
	}

}
