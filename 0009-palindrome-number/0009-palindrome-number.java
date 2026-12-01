class Solution {
    public boolean isPalindrome(int x) {int d = x;
        int rev = 0; int rem = 0;
        while(x>0){
 rem = x%10;
 rev = 10*rev+rem;
 x= x/10;
        }
       
   return d==rev; }
}