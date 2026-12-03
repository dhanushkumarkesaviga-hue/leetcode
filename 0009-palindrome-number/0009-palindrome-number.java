class Solution {
    public boolean isPalindrome(int x) {int d = x;
      String r = x+"";
       StringBuilder sb = new StringBuilder(r);
       sb.reverse()
       ;
       
       
   return r.equals(sb+""); }
}