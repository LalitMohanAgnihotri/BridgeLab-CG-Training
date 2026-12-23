package Day5_Questions;
public class GridRowZeroCleaner {
  public static void main(String[] args){
    int[][] matrix = {{1, 2, 3}, {4, 0, 6}, {7, 8, 9}};
    int rows = matrix.length;
    int cols = matrix[0].length;
    int[] row = new int[rows];
    int[] col = new int[cols];
    for(int i=0;i<rows;i++){
      for(int j=0;j<cols;j++){
        if(matrix[i][j]==0){
          row[i]=1;
          col[j]=1;

        }
      }
    }
    for(int i=0;i<rows;i++){
      for(int j=0;j<cols;j++){
        if(row[i]==1 || col[j]==1){
          matrix[i][j]=0;
        }
      }
    }

    for(int i=0;i<rows;i++){
      for(int j=0;j<cols;j++){
        System.out.print(matrix[i][j]+" ");
      }
      System.out.println();
    }
  }
}