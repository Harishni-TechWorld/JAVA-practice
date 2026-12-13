package harsh1;

import java.util.Arrays;

public class SortedArray {
	public boolean targetNum(int[] nums,int target) {
		int left=0;
		int right=nums.length-1;
	    
		
		while(left<right) {
		   int sum=nums[left]+nums[right];
		   if(sum==target) {
			   return true;
		   }else if(sum<target) {
			   left++;
		   }else {
			   right--;
		   }
		}
		   return false;
	}
	public static void main(String[] args) {
		int[] nums= {-4,-1,0,3,10};
		int target=9;
		
		SortedArray s1=new SortedArray();
		
		boolean result=s1.targetNum(nums,target);
		System.out.println("Sorted Array:"+result);
		
		
		
	}

}
