class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int ind = 0;
        int r = nums.length - 1;
        int l = ind + 1;
        Arrays.sort(nums);
        HashSet<List<Integer>> set = new HashSet<>();
       
        int sum = 0;
        while (ind < nums.length-2) {
            if ( ind< nums.length-2 &&!(l <r)) {
                ind++;
                l = ind + 1;
                r = nums.length - 1; continue;
            }
            sum = nums[ind] + nums[l] + nums[r];
            if (sum == 0) {
                 List<Integer> list = new ArrayList<>();
                list.add(nums[ind]);
                list.add(nums[l]);
                list.add(nums[r]);
                Collections.sort(list);
                if (!set.contains(list)) {
                    set.add(list);
                    ans.add(list);
                }
                r--;
                l++;
               
            } else if (sum > 0) {
                r--;
            } else {
                l++;
            }

        }
        return ans;
    }
}
