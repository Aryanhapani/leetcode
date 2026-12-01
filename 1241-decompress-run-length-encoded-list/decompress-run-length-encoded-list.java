class Solution {
    public int[] decompressRLElist(int[] nums) {

    ArrayList<Integer> list1=new ArrayList<>();

       
        for (int i=0;i<nums.length-1;i=i+2) {
           int frq=nums[i];
           int val=nums[i+1];
          for (int j=1;j<=frq;j++){
              list1.add(nums[i+1]);
          }
       }

       int arr[]=list1.stream().mapToInt(i->i).toArray();

       return arr;
    }
}