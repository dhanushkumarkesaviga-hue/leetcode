class Solution {
public:
    bool isHappy(int n) { int digit =0;long ans=0;
      for(int i =0;i<=6;i++){
        ans=0;
 while(n!=0){  
digit = n%10;
ans = ans+digit*digit;
n=n/10;}
if(ans==1){
    return true;
}else {
    n=ans;
}}
  
    
      
    
    return false;}
};