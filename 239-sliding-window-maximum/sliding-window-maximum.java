class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq= new ArrayDeque<>();
        //store indexes in dq not values
        int n= nums.length;
        int[] ans= new int[n-k+1];
        int ansIndex=0;

        // step 1:process frst k size window
        for(int i=0;i<k;i++)
        {
            int element = nums[i];
             //insert krne se phle deque m chek kro ki koi number inserting number se chota to nhi
        //agr hai to aise number remove kro> isse ye hoga ki current window ka max sabse frst m rkha hoga

            while(!dq.isEmpty() && nums[dq.peekLast()]< element)
            {
                dq.pollLast();
            }
            //in any condition chahe remove kro ya nhi, insert to krna hi h
            dq.offerLast(i);
        }
        //find ans for frst window
        ans[ansIndex++]=nums[dq.peekFirst()];

        //step2
        //rem windows ko explore kro: reove>addition>ans, same as above
        for(int i=k;i<n;i++)
        {
            //remove
            while (!dq.isEmpty() && dq.peekFirst() <= i - k)
            {
                dq.pollFirst();
            }
            //addition
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i])
            {
                dq.pollLast();
            }
            //current element k index ko insert to kra hi h 
            dq.offerLast(i);

            //ans
            ans[ansIndex++] = nums[dq.peekFirst()];
           }
           return ans;

    }
}