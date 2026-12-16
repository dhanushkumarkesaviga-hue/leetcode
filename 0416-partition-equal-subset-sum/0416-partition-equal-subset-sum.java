class Solution {
    public boolean canPartition(int[] nums) {
   
   int total =0;
      for(int g =0;g<nums.length;g++){
total+=nums[g];
      }
      if(total%2!=0){
        return false;
      }
      int find = total/2;
         boolean  dp [ ]= new boolean [find+1];
          dp[0]=true;
      for(int num:nums){
 for(int i=find;i>=num;--i){
       
     dp[i]=dp[i]||dp[i-num];
        if(dp[find]) return true;
 
      }
      }
     


  return dp[find];  }
}