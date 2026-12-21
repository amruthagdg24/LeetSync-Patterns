class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length-1, max = Integer.MIN_VALUE;
        while(left < right){
            int len = right - left;
            int bre = Math.min(height[right],height[left]);
            int area = len*bre;
            max = Math.max(area,max);
            if(height[right] <= height[left]){
                right--;
            }
            else{
                left++;
            }
        }
        return max;
    }
}