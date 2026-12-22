package Day4_Questions;
public class Q3_SaddlePoint{
     public static void main(String[] args) {
      int[][] g = { {3,7,8}, {9,11,13}, {15,16,17} };
      int rows = g.length;
      int cols = g[0].length;
      for (int i = 0; i < rows; i++) {
        int minRow = g[i][0];
        int minColIndex = 0;
        for (int j = 1; j < cols; j++) {
          if (g[i][j] < minRow) {
            minRow = g[i][j];
            minColIndex = j;
          }
        }
        boolean isSaddlePoint = true;
        for (int k = 0; k < rows; k++) {
          if (g[k][minColIndex] > minRow) {
            isSaddlePoint = false;
            break;
          }
        }
        if (isSaddlePoint) {
          System.out.println("Saddle Point: " + minRow);
          return;
        }
      }
       
    }
}
