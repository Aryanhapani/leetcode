class Solution {
    public void rotate(int[][] mat) {
          int rows=mat.length;
       int cols=mat[0].length;

       for (int i=0; i<rows; i++) {
           for (int j=0+i; j<cols; j++) {
               int temp=mat[i][j];
               mat[i][j]=mat[j][i];
               mat[j][i]=temp;
           }
       }

       for (int i=0;i<rows;i++) {
           int k=0;
           int l=cols-1;
           while (k<l) {
               int temp=mat[i][k];
               mat[i][k]=mat[i][l];
               mat[i][l]=temp;
               k++;
               l--;
           }
       }

    }
}