class Solution {
    public int[] sortArrayByParityII(int[] nums) {
         int nums2[]=new int[nums.length];

    //    Arrays.sort(nums);


       int j=0;
       for(int i=0;i<nums.length;i++){
        if(nums[i]%2==0){
            nums2[j]=nums[i];
            j=j+2;
        }
       }



       
       int k=1;
       for(int i=0;i<nums.length;i++){
        if(nums[i]%2!=0){
            nums2[k]=nums[i];
            k=k+2;
        }
       }

       return nums2;
    }
}