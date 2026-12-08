class Solution {
      public static boolean check(String s,char x){
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)==x){
                return true;
            }
        }
        return false;
    }
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list=new ArrayList<>();

       for (int i=0;i<words.length;i++){
           if (check(words[i],x)){
              list.add(i);
           }
       }

       return list;
    }
}