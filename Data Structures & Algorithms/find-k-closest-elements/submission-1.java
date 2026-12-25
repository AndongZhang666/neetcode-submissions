class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l = 0, r = arr.length - 1, absL, absR;
        List<Integer> res = new ArrayList<>();
        while( r - l  + 1 > k){
            if (Math.abs(arr[r] - x) >= Math.abs(arr[l] - x)) r--;
            else l++;
        }
        for (int i = l; i <= r; i++){
            res.add(arr[i]);
        }
        return res;
    }
}