class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int[] abs = new int[gas.length];
        int summ = 0;
        for (int i = 0; i < gas.length; i++){
            int value = gas[i] - cost[i];
            abs[i] = value;
            summ += value;
        }

        if (summ < 0) return -1;

        int l = 0, lm = 0, tank = 0, max = 0;
        for (int i = 0; i < abs.length + 1; i++){
            
            int r = i % abs.length;
            tank += abs[r];
            if (tank > max){
                max = tank;
                lm = l;
            } else if (tank < 0) {
                tank = 0;
                max = 0;
                l = (r + 1) % abs.length;
            }
        }
        return lm;
    }
}
