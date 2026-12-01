class Solution {
    public int findLucky(int[] arr) {
      HashMap<Integer,Integer> map=new HashMap<>();
      HashMap<Integer,Integer> map2=new HashMap<>();
      for(int i=0;i<arr.length;i++)
      {
          if (map.containsKey(arr[i])){
              map.put(arr[i],map.get(arr[i])+1);
          }else{
              map.put(arr[i],1);
          }
      }

      for (Map.Entry<Integer,Integer> entry : map.entrySet()) {
          if (entry.getValue().equals(entry.getKey())){
              map2.put(entry.getKey(),entry.getValue());
          }
      }


      int max=0;
      for (Map.Entry<Integer,Integer> entry : map2.entrySet()) {
          if (entry.getKey()>max){
              max=entry.getKey();
          }
      }

      if (map2.isEmpty()){
          return -1;
      }


      return max;


    }
}