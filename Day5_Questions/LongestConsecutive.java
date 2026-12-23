package Day5_Questions;
import java.util.Arrays;

public class LongestConsecutive{
  public static void main(String[] args){
    int arr[]={100, 4, 200, 1, 3, 2};
    Arrays.sort(arr);
    int maxCount=0;
    for(int i=0;i<arr.length;i++){
      int count=1;
      for(int j=0;j<arr.length;j++){
        if(arr[j]==arr[i]){
          continue;
        }
        if(arr[j]==arr[i]+count){
          count++;
        }
      }
      maxCount=Math.max(maxCount,count);
    }
    System.out.println("Longest Consecutive Sequence Length "+maxCount);
  }
}