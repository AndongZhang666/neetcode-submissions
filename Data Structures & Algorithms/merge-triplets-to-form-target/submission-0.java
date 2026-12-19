class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] res = new boolean[3];
        for ( int i = 0; i < triplets.length; i++){
            if (triplets[i][0] == target[0] && triplets[i][1] <= target[1] && triplets[i][2] <= target[2] ){
                res[0] = true;
            }
            if (triplets[i][1] == target[1] && triplets[i][0] <= target[0] && triplets[i][2] <= target[2] ){
                res[1] = true;
            }
            if (triplets[i][2] == target[2] && triplets[i][1] <= target[1] && triplets[i][0] <= target[0] ){
                res[2] = true;
            }
        }
        if (res[0] && res[1] && res[2]) return true;
        else return false;
    }
}
