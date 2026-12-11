class Solution {
    public int jump(int[] nums) {
        
        int n = nums.length;

        int CurrEnd = 0;
        int FarthestEnd = 0;
        int Jumps = 0;

        for(int i = 0; i<n-1; i++){

            FarthestEnd = Math.max(FarthestEnd, i+nums[i]);

            if(i==CurrEnd){
                Jumps++;
                CurrEnd = FarthestEnd;

                if(CurrEnd >=n-1){
                    break;
                }
            }
        }

        return Jumps;
    }
}
