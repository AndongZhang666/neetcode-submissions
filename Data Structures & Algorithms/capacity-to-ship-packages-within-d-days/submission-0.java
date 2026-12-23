class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l = 0, r = 0;
        for (int w : weights){
            if (w > l) l = w;
            r += w;
        }
        int res = r;
        while (l <= r){
            int mid = l + (r - l) / 2;
            if (getDays(weights, mid) > days) {
                l = mid + 1;
            }
            else if (getDays(weights, mid) <= days) {
                res = Math.min(r, mid);
                r = mid  - 1;
            }
        }
        return res;
    }

    public int getDays(int[] weights, int limit){
        int temp = 0;
        int count = 1;
        for (int w : weights){
            if (w + temp > limit){
                count += 1;
                temp = w;
            } else temp += w;
        }
        return count;
    }
}