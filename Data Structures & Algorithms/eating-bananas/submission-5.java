class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = -1;
        for (int pile : piles){
            if (pile > max) max = pile;
        }
        int r = max;
        int l = 1;
        int prev = -1;
        long calHours = -1;
        int mid = -1;
        while (l <= r) {
            mid = (l + r) / 2;
            calHours = calHours(piles, mid);
            if ( calHours > h){
                l = mid + 1;
            } else if (calHours <= h) {
                prev = mid;
                r = mid - 1;
            };
        }
        return prev;
    }

    public long calHours(int[] piles, int k){
        long res = 0L;
        for (int i = 0; i < piles.length; i++){
            res += Math.ceilDiv(piles[i], k);
        }
        return res;
    }
}
