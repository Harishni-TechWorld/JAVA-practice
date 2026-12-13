package harsh1;

public class matrices2D {
	    public int maximumWealth(int[][] accounts) {
	        
	        int maxWealth=0;
	       
	        for(int r=0;r<accounts.length;r++){
	        	 int wealthSum =0;
	            for(int c=0;c<accounts[r].length;c++){
	               wealthSum+=accounts[r][c];   
	            }
	            maxWealth=Math.max(maxWealth,wealthSum);
	        }
	        return maxWealth;
	    }
	    public static void main(String[] args){
	    	int[][] matrix= {{1,2,3},{3,2,1}};
	    	
	    	matrices2D m1=new matrices2D();
	    	int result=m1.maximumWealth(matrix);
	    	
	    	System.out.println("Sum of 2D matrices:"+result);
	    	
	    	
	    }
	}



