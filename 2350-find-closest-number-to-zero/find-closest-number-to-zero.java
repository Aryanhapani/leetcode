class Solution {
    public int findClosestNumber(int[] nums) {
          Arrays.sort(nums);


        int num1=Integer.MIN_VALUE;
        int num2=Integer.MAX_VALUE;
        for (int i=0;i<nums.length;i++) {
            if (0 <= nums[i]){
                num1=nums[i];
                break;
            }
        }

        for (int i=0;i<nums.length;i++) {
            if (0 > nums[i]){
                num2=nums[i];
            }
        }

        if (num2==Integer.MAX_VALUE){
            return num1;
        }

        if(num1==Integer.MIN_VALUE){
            return num2;
        }

         

        if (Math.abs(num1) > Math.abs(num2)){
           return num2;
        }

      return num1;
    }
}