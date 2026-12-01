class Solution {
    public boolean isMonotonic(int[] arr) {
        boolean flag1=true;
        boolean flag2=true;
        
        //increasing order
        for (int i=0;i<arr.length-1;i++) {
           if (arr[i]>arr[i+1]) {
               flag1=false;
           }
        }

        for (int i=0;i<arr.length-1;i++) {
            if (arr[i]<arr[i+1]) {
                flag2=false;
            }
        }
        
        if (flag1==false && flag2==false){
            return false;
        }

        return true;

    }
}