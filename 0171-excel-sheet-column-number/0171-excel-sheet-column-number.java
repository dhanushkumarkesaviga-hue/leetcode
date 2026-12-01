class Solution {
    public int titleToNumber(String c) {
       int  sum=0;
      for(int i = 0;i<c.length();i++)
{
    int digit = (c.charAt(c.length()-i-1))-64;
    sum += digit*Math.pow(26,i);
}
         
   return sum; }
}