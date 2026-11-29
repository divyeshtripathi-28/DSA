class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int tank = 0;
        int start = 0;
        int i = 0;
        int sumGas = 0;
        int sumCost = 0;

        for(int j = 0; j < gas.length; j++) {
            sumGas += gas[j];
            sumCost += cost[j];
        }

        if(sumGas < sumCost) {
            return -1;
        }

        while(i < gas.length) {
            tank += gas[i] - cost[i];

            if(tank < 0) {
                tank = 0;
                start = i + 1;
            }

            i++;
        }

        if(start < gas.length) {
            return start;
        }

        return -1;
    }
}