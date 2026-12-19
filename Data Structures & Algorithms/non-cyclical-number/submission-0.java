class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while (true){
            int num = happy(n);
            if (num == 1) return true;
            if (set.contains(num)) return false;
            set.add(n);
            n = num;
        }
    }

    public int happy(int n){
        List<Integer> lst = new ArrayList<>();
        while (n != 0){
            lst.add(n % 10);
            n = n / 10;
        }
        int res = 0;
        for (int num: lst){
            res += num * num;
        }
        return res;
    }
}
