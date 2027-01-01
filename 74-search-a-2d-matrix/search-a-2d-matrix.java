class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
          int rows=mat.length;
        int cols=mat[0].length;
        int row=-1;


int p=0;
       int q=rows-1;
       while (p<=q) {
           int mid=(p+q)/2;
           if (mat[mid][0]<=target && mat[mid][cols-1]>=target) {
               row=mid;
               break;
           } else if (mat[mid][0] >target) {
               q=mid-1;
           }else{
               p=mid+1;
           }
       }
     
     if(row==-1){
        return false;
     }

    
            int j=0;
            int k=cols-1;
            while (j<=k) {
                int mid=(j+k)/2;
                if (mat[row][mid]==target) {
                   
                     return true;
                } else if (mat[row][mid]>target) {
                    k=mid-1;
                }else{
                    j=mid+1;
                }


            


        }
        return false;
    }
}