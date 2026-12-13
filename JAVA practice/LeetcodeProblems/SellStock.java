package harsh1;

public class SellStock {
	public int BuySellStock(int[] prices) {
		
		int min_prices=Integer.MAX_VALUE;
		int max_profit=0;
		
		for(int i=0;i<prices.length;i++) {
			if(prices[i]<min_prices) {
				min_prices=prices[i];
			}else {
			max_profit=Math.max(max_profit, prices[i]-min_prices);
		}
		}
		return max_profit;
	}
	public static void main(String[] args) {
		int[] prices= {10,1,5,6,7,1};
		
		SellStock s1=new SellStock();
		int result=s1.BuySellStock(prices);
		
		System.out.println("Buy and sell Stock:"+result);
		}
}
