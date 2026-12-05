class Solution {
    public boolean checkIfExist(int[] nums) {
      Arrays.sort(nums);

        
        for (int i=0;i<nums.length;i++) {

            int k=0;
            int m=nums.length-1;
            while (k<=m) {
                int mid=(k+m)/2;
                if (nums[mid]==2*nums[i] && mid!=i) {
                  return true;
                }else if(nums[mid]<2*nums[i]) {
                    k=mid+1;
                }else{
                    m=mid-1;
                }

            }
        }
        return false;
    }
}