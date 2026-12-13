package harsh1;

import java.util.Arrays;

public class TwoSum {
	    public int[] twoSum(int[] numbers, int target) {
	        int left=0;
	        int right=numbers.length-1;
	        int sum=0;
	       

	        for(int i=0;i<numbers.length;i++){
	            sum=numbers[left]+numbers[right];
	             if(sum<target){
	                left++;
	             }
	             if(sum>target){
	                right--;
	             }
	             if(sum==target){
	                return new int[]{left+1,right+1};
	             }
	        }
	        return new int[]{left+1,right+1};
	    }
	    public static void main(String[] args) {
	    	int[] numbers= {2,7,11,15};
	    	int target=9;
	    	
	    	TwoSum t1=new TwoSum();
	    	int[] result=t1.twoSum(numbers, target);
	    	System.out.println("Two Sum:"+Arrays.toString(result));
	    }
	}

