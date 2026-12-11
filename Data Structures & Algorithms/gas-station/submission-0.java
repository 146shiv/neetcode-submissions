class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int n = gas.length;

        int TotalGas = 0;
        int TotalCost = 0;

        for(int i  = 0; i<n; i++){
            TotalGas+=gas[i];
            TotalCost+=cost[i];
        }

        if(TotalGas < TotalCost){
            return -1;
        }
        
        int  CurrentGas =0; 
        int StartIndex = 0;
        for(int i =0; i<n; i++){
            CurrentGas+=gas[i]-cost[i];

            if(CurrentGas < 0){
                StartIndex = i+1;
                CurrentGas = 0;
            }
        }
        return StartIndex;
    }
}
