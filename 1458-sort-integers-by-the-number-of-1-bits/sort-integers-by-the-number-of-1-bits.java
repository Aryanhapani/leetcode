class Solution {
    public int[] sortByBits(int[] arr) {
      Integer[] wrapper= Arrays.stream(arr).boxed().toArray(Integer[]::new);
      Arrays.sort(wrapper,(a,b)-> Integer.bitCount(a)==Integer.bitCount(b) ? a - b : Integer.bitCount(a) - Integer.bitCount(b)) ;
     return Arrays.stream(wrapper).mapToInt(Integer::intValue).toArray();
    }
}