/* 2. Grid 90-Degree Clockwise Floor Plan Rotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
2. Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3] */
package Day4_Questions;

public class Q2_MatrixRotate {
  public static void main(String[]args){
    int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    int n = matrix.length;
    int m = matrix[0].length;
    for(int i=0;i<n;i++){
      for(int j=i;j<m;j++){
        int temp=matrix[i][j];
        matrix[i][j]=matrix[j][i];
        matrix[j][i]=temp;
      }
    }
    for(int i=0;i<n;i++){
      int left=0;
      int right=m-1;
      while(left<right){
        int temp=matrix[i][left];
        matrix[i][left]=matrix[i][right];
        matrix[i][right]=temp;
        left++;
        right--;
      }
    }
    for(int i=0;i<n;i++){
      for(int j=0;j<m;j++){
        System.out.print(matrix[i][j]+" ");
      }
      System.out.println();
    }
  }
}
