class Solution {
    public int diagonalSum(int[][] mat) {
        int col=mat[0].length;
    int row=mat.length;

    int count=0;
    for (int i=0;i<row;i++) {
        for (int j=0;j<col;j++) {
            if (i==j) {
                count+=mat[i][j];
            }

            if (i==j && i+j==row-1){
                continue;
            }

            if (i+j==row-1) {
                count+=mat[i][j];
            }
        }
     
    
    }
     return count;
}
}