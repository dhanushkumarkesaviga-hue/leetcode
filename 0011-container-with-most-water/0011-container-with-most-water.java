class Solution {
    public int maxArea(int[] height) {
        int l = 0;
        int r = height.length - 1;
        int max = 0;            int maxarea = 0;
        while (l < r) {
            int minhight = Math.min(height[l], height[r]);

            maxarea = Math.max(minhight * (r - l), maxarea);
            max = maxarea;
            if (height[r]<= height[l]) {
            r--;
            } else {
                l++;
            }
        }
        return max;
    }
}