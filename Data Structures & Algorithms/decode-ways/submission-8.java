class Solution {
    public int numDecodings(String s) {
        int dp0 = 0, dp1, dp2;
        char ch2 = s.charAt(s.length() - 1);
        dp2 = ch2 == '0' ? 0 : 1;
        if (s.length() == 1){
            return dp2;
        }
        char ch1 = s.charAt(s.length() - 2);
        if (ch1 == '0'){
            dp1 = 0;
        } else if ((ch1 == '1' || ch1 == '2') && (ch2 >= '0' && ch2 <= '6')){
            dp1 = 1 + dp2;
        } else {
            dp1 = dp2;
        }
        if (s.length() == 2){
            return dp1;
        }
        
        char ch0;

        for (int i = s.length() - 3; i >= 0; i--){
            ch0 = s.charAt(i);
            ch1 = s.charAt(i + 1);
            if (ch0 == '0'){
                dp0 = 0;
            } else {
                dp0 = dp1;
            }
            
            if (ch0 == '1' || (ch0 == '2' && ch1 >= '0' && ch1 <= '6')){
                dp0 += dp2;
            }

            System.out.println(dp0 + " " + dp1 + " " + dp2);
            dp2 = dp1;
            dp1 = dp0;
            
        }

        return dp0;
    }
}
