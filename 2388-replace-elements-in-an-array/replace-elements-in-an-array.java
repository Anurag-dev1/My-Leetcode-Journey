class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int pos[] = new int[1000001];

        for(int i = 0 ; i< n ; i++){
            pos[nums[i]] = i;
        }
        for(int [] op : operations){
            int i = pos[op[0]];
            nums[i] = op[1];
            pos[op[1]] = i;
        }
        return nums;
    }
}