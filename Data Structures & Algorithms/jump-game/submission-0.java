class Solution {
    public boolean canJump(int[] nums) {
        
        int n = nums.length;

        int MaxIndex=0;

        for(int i = 0; i<n; i++){
            if(i > MaxIndex){
                return false;
            }else{
                MaxIndex = Math.max(MaxIndex, i+nums[i]);
            }
        }
        return true;
    }
}
