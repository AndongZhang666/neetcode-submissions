class Solution {
    /**
     * @param {number} n
     * @return {number}
     */
    tribonacci(n) {
        let t0 = 0, t1 = 1, t2 = 1;
        if (n == 0) return t0;
        if (n == 1) return t1;
        if (n == 2) return t2;
        let temp;
        for (let i = 0; i < n - 2; i++){
            temp = t0 + t1 + t2;
            t0 = t1;
            t1 = t2;
            t2 = temp;
        }
        return t2;
    }
}
