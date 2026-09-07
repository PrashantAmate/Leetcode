class Solution {
    public int distinctSubseqII(String s) {
        int mod = 1_000_000_007;
        long total = 1; 
        long[]last = new long[26];

        for(char c : s.toCharArray()) {
            long newTotal =(2*total % mod - last[c-'a']+mod) % mod;
            last[c-'a'] = total;
            total = newTotal;
        }

         return (int)((total- 1 +mod)% mod);
    }

}