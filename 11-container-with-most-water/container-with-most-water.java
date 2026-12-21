class Solution {
    public int maxArea(int[] height) {
        int left=0, right=height.length-1, max_area=0;
        while(left<right)
        {
            int width=(right -left);
            int h=Math.min(height[left], height[right]);
            int area= width*h;
            max_area= Math.max(area, max_area);

            if(height[left]<height[right])
            {
                left++;
            }
            else {
                right--;
            }

        }
        return max_area;
    }
}