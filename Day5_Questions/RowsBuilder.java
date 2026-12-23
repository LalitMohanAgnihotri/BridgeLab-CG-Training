package Day5_Questions;
public class RowsBuilder{
  public static void main (String[] args){
    int row=5;
    for(int i=0;i<row;i++){
      int val=1;
      for(int j=0;j<=i;j++){
        System.out.print(val+" ");
        val=val*(i-j)/(j+1);
      }
      System.out.println();
    }
  }
}