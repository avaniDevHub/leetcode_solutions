class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max_ones=0, ones=0;
        for(int i:nums)
        {
            if(i==1)
            {
                ones++;
                max_ones=Math.max(ones, max_ones);
            }
            else{
                ones=0;
            }
        }
        return max_ones;

    }
}