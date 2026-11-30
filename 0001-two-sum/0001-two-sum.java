class Solution {
    public int[] twoSum(int[] nums, int target) {
        int a[] =new int [2]; int t=0;int j=0;
        for(int i=0;i<nums.length-1;i++){
          
            t = target - nums[i];
            a[0]=i; j=i+1;
            while((j<=nums.length-1)){
                if(nums[j]==t)
                {a[1]=j;
                return a;}
                 j++;
            }
        }
   return a; }
}