package Day5_Questions;
public class StockPriceSingle{
  public static void main(String[] args){
    int arr[]={70, 15, 50, 30, 65, 40};
    int minPrice=arr[0];
    int maxProfit=0;

    for(int i=1;i<arr.length;i++){
      if(arr[i]<minPrice){
        minPrice=arr[i];
      }
      maxProfit=Math.max(maxProfit,arr[i]-minPrice);
    }
    System.out.println("Maximum Profit "+maxProfit + " Buy @ "+ minPrice + " Sell @ "+ (minPrice+maxProfit));
  }
}