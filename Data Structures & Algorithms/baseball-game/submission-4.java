class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> dq = new ArrayDeque<>();
        for (String s: operations) {
            if (s.equals("+")){
                int num1 = dq.pop();
                int num2 = dq.pop();
                int num3 = num1 + num2;
                dq.push(num2);
                dq.push(num1);
                dq.push(num3);
            } else if (s.equals("C")){
                dq.pop();
            } else if (s.equals("D")){
                int num1 = dq.peekFirst();
                int num3 = num1 * 2;
                dq.push(num3);
            } else {
                dq.push(Integer.parseInt(s));
            }
        }

        int res = 0;
        while (!dq.isEmpty()){
            res += dq.pop();
        }
         return res;
    }
}