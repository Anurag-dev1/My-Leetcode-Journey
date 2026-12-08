class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;

        for(int i : nums)
        sum+=i;

        int n = nums.length;
        long left = 0;
        long right; 
        long res = Integer.MAX_VALUE;
        int idx = -1;
        for(int i = 0 ; i < n ; i++){
            left += nums[i];
            long left_avg = (left/(i+1));
            right = sum - left;

            long right_avg = (i==n-1)? 0 : right/(n-i-1);

            long diff = Math.abs(left_avg - right_avg);
            if(res > diff){
                res = diff;
                idx = i;
            } 
        }

        return (int) idx;
    }
}