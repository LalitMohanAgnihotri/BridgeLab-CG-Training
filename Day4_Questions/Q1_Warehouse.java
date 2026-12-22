/*. Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input


3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5] */

package Day4_Questions;
import java.util.Scanner;
public class Q1_Warehouse {
  public static void main(String[]args){
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter the no of rows");
    int rows=sc.nextInt();
    System.out.println("Enter the no of columns");
    int cols=sc.nextInt();
    int matrix[][]=new int[rows][cols];
    System.out.println("Enter the elements of the matrix");
    for(int i=0;i<rows;i++){
      for(int j=0;j<cols;j++){
        matrix[i][j]=sc.nextInt();
      }
    }
    int top=0;
    int bottom=rows-1;
    int left=0;
    int right=cols-1;
    while(top<=bottom && left<=right){
      for(int i=left;i<=right;i++){
        System.out.print(matrix[top][i]+" ");
      }
      top++;
      for(int i=top;i<=bottom;i++){
        System.out.print(matrix[i][right]+" ");
      }
      right--;

      
      if(top<=bottom){
        for(int i=right;i>=left;i--){
          System.out.print(matrix[bottom][i]+" ");
        }
        bottom--;
      }
      if(left<=right){
        for(int i=bottom;i>=top;i--){
          System.out.print(matrix[i][left]+" ");
        }
        left++;
      }
    }
  }
}
