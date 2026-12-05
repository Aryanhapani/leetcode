class Solution {
    public boolean checkIfExist(int[] nums) {
         HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();

        for (int i=0;i<nums.length;i++) {
           map.put(nums[i],i);
        }

        boolean flag=false;
        for (int i=0;i<nums.length;i++) {
           
            if (map.containsKey(2*nums[i]) && map.get(2*nums[i])!=i) {
                   flag=true;
                     break;
            }
        }

        return flag;
    }
}