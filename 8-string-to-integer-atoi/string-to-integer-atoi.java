class Solution {
    public int myAtoi(String s) {
        long newdigit=0;
        int sign=1;
        boolean flag=false;

        for(int i=0;i<s.length();i++){
        
        if(s.charAt(i)==' ' && !flag){
            continue;
        }

        else if(s.charAt(i)=='+' || s.charAt(i)=='-'){

            if(flag){
                break;
            }

            if((i > 0 && s.charAt(i-1)=='+') ||(i> 0 && s.charAt(i-1)=='-')){
                break;

            }

            if(i+1 < s.length() && s.charAt(i)==' '){
                break;
            }

              if(i+1 < s.length() && s.charAt(i+1)==' '){
                break;
            }

            sign=(s.charAt(i)=='-') ? -1: 1;

        }
        else if(s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digit=s.charAt(i)-'0';

             if (newdigit > Integer.MAX_VALUE / 10 ||
                (newdigit == Integer.MAX_VALUE / 10 &&
                        digit > (sign == 1 ? 7 : 8))) {
            return sign == 1
                    ? Integer.MAX_VALUE
                    : Integer.MIN_VALUE;
        }

            flag=true;
            newdigit=newdigit*10 + digit;
            
          }else{


            break;
          }


        
        }
        
        return (int)newdigit*sign;
        
            }
}