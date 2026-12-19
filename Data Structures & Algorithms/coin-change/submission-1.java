class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] arr = new int[amount + 1];
        for (int i = 1; i <= amount; i++){
            arr[i] = (int) 1e9;
        }
        for (int i = 0; i <= amount; i++){
            for (int j = 0; j < coins.length; j++){
                if (i >= coins[j]){
                    arr[i] = Math.min(arr[i], arr[i - coins[j]] + 1);
                }
            }
        }
        return arr[amount] == (int) 1e9 ? -1 : arr[amount];
    }
}
