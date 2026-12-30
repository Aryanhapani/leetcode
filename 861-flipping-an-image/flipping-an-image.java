class Solution {
    public int[][] flipAndInvertImage(int[][] mat) {
           int row=mat.length;
      int col=mat[0].length;
      for(int i=0;i<row;i++) {
          int j=0;
          int k=col-1;
          while(j<k) {
              int temp=mat[i][j];
              mat[i][j]=mat[i][k];
              mat[i][k]=temp;
              j++;
              k--;
          }


   }

      for(int l=0;l<row;l++) {
          for(int m=0;m<col;m++) {
              if (mat[l][m]==0) {
                  mat[l][m]=1;
                 
              }else{
                  mat[l][m]=0;
                 
              }
          }
          
      }

      return mat;
    }
}