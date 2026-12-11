class Solution {
    public int maxSubArray(int[] nums) {
        
        int n = nums.length;

        int MaxSum = nums[0];
        int CurrSum = nums[0];

        for(int i = 1; i<n; i++){
            
            CurrSum = Math.max(nums[i], CurrSum+nums[i]);

            MaxSum = Math.max(MaxSum, CurrSum);
        }

        return MaxSum;
    }
}
