class Solution {
public:
    bool isPowerOfTwo(int n) {
       long ans=1;
        while(n>=ans){
            if(n==ans){
return true;
            }
            ans=2*ans;
        }
   return false; }
};