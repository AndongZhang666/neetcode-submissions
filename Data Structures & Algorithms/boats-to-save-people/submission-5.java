class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int res = 0, l = 0, r = people.length - 1;
        while (l <= r){
            res++;
            int curWeight = people[r];
            r--;
            if (curWeight == limit){
                continue;
            }
            
            if (curWeight + people[l] <= limit){
                l++;
            }
        }
        return res;
    }
}