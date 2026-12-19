class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        for (int i = nums1.length - 1; i >= 0; i--){
            int num1;
            int num2;
            if (p1 >= 0) {
                num1 = nums1[p1];
            } else {
                nums1[i] = nums2[p2];
                p2--;
                continue;
            }
            if (p2 >= 0) {
                num2 = nums2[p2];
            } else {
                return;
            }

            if (num1 > num2){
                nums1[i] = nums1[p1];
                p1--;
            } else {
                nums1[i] = nums2[p2];
                p2--;
            }
        }

        return;
    }
}