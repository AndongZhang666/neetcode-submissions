class Solution {
    public int mySqrt(int x) {
        long l = 0;
        long r = x;
        while (l < r){
            long mid = l + (r - l) / 2;
            long square1 = mid * mid;
            long square2 = (mid + 1) * (mid + 1);
            if (square2 < x) l = mid + 1;
            else if (square2 == x) return (int) mid + 1;
            else if (square1 <= x) return (int) mid;
            else r = mid - 1;
        }
        return (int) l;
    }
}