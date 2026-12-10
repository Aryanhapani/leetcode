class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
         Arrays.sort(arr1);

        HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
        for(int i=0;i<arr1.length;i++){
            if (map.containsKey(arr1[i])){
                map.put(arr1[i],map.get(arr1[i])+1);
            }else{
                map.put(arr1[i],1);
            }
        }
       

        ArrayList list=new ArrayList();

       for (int i=0;i<arr2.length;i++){
           for (int j=0;j<map.get(arr2[i]);j++){
              list.add(arr2[i]);

           }
       }

       for (int i=0;i<arr1.length;i++) {
           if (!list.contains(arr1[i])) {
               for (int j=0;j<map.get(arr1[i]);j++){
                   list.add(arr1[i]);
               }

           }
       }
      
      int[] res=new int[list.size()];
      for (int i=0;i<list.size();i++){
          res[i]=(int)list.get(i);
      }
       




     return res;
    }
}