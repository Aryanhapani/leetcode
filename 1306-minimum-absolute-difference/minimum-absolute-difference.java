class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] nums) {
          List<List<Integer>> finallist = new ArrayList<>();

        Arrays.sort(nums);
        

        int minimumdiff = Integer.MAX_VALUE;

        int i = 0;
        int j = i + 1;
        while (j < nums.length) {
            if (Math.abs(nums[i] - nums[j]) < minimumdiff) {
                minimumdiff = Math.abs(nums[i] - nums[j]);
            }
            i++;
            j++;

        }
        


        int k=0;
        int m=k+1;
        while (m < nums.length) {
            if (Math.abs(nums[k] - nums[m])==minimumdiff) {
                List<Integer> list = new ArrayList<>();
                list.add(nums[k]);
                list.add(nums[m]);
                finallist.add(list);
            }
            k++;
            m++;

        }
        return finallist;
    }
}