class Solution {
    public int[][] transpose(int[][] mat) {
        int col=mat[0].length;
        int row=mat.length;
        int[][] mat2=new int[col][row];

        for(int j=0;j<col;j++){
            for(int i=0;i<row;i++){
                mat2[j][i]=mat[i][j];
            }
        }

        return mat2;
    }
}