class Solution {
    public int dominantIndex(int[] nums) {
         int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++) {
            if(nums[i]>max) {
                max=nums[i];
            }
        }
       


        boolean flag=false;
        for(int i=0;i<nums.length;i++) {
            if (nums[i]==max){
                continue;
            }
            
            if (nums[i]*2>max) {
                flag=true;
            }
        }

        if (flag==false){
            for (int i=0;i<nums.length;i++) {
                if (nums[i]==max){
                    return i;
                }
            }
        }

        return -1;

    }
}