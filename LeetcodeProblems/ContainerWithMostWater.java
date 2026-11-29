package harsh1;

public class ContainerWithMostWater {
	    public int maxArea(int[] height) {
	        int left=0;
	        int right=height.length-1;
	        int maxArea=0;
	        
	        while(left<right){
	            int currentWidth=right-left;
	           int effectiveHeight=Math.min(height[left],height[right]);
	            int area =currentWidth*effectiveHeight;

	           if(height[left]<height[right]){
	            left++;
	           }else{
	            right--;
	           }
	           maxArea=Math.max(maxArea,area);
	        }
	        return maxArea;
	    }
	    public static void main(String[] args) {
	    	int[] height= {1,8,6,2,5,4,8,3,7};
	    	
	    	ContainerWithMostWater obj=new ContainerWithMostWater();
	    	int result=obj.maxArea(height);
	    	System.out.println("Container with most Water:"+result);
	    }
	}

