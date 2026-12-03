class Solution {
    public int myAtoi(String s) {
        int c=0; int t=0;
        s=s.trim();long n =0;
        for(int i=0;i<s.length();i++){
if(Character.isDigit(s.charAt(i))){
    
   t++;
      n = n*10+s.charAt(i)-'0';

                if (c!=1 && n > Integer.MAX_VALUE)
                    return  Integer.MAX_VALUE;
                    else if(c==1 && -n < Integer.MIN_VALUE){
                        return Integer.MIN_VALUE;
                    }
}
     else{
          if(t==0&&(s.charAt(i)=='-'||s.charAt(i)=='+')){
      t++;
       c = (s.charAt(i)=='-')?1:2;
        continue;
    }else{
        break;
    }
     }   }
        if(c==1){
            return (int)(-n);
        }
   return (int)n; }
}