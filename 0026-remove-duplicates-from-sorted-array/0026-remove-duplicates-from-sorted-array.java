class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])){
          count++;
          set.add(nums[i]);
            }
        } int j = 0;
        for(int i = 0; i<nums.length;i++){
            if(nums[i]!= nums[j]){
                j++;
                nums[j]=nums[i];
                }
        }
    return count;}
}