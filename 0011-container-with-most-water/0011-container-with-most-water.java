class Solution {
    public int maxArea(int[] height) {
        int maxwater=0;
        int left=0;
        int right=height.length-1;
        while(left<right){
            int width=right-left;
            int barheight=Math.min(height[left],height[right]);
            maxwater=Math.max(maxwater,width*barheight);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxwater;
    }
}