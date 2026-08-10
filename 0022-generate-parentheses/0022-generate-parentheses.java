class Solution {
    void f(int open, int close, String cur, List<String> ans) {
        if (open == 0 && close == 0) {
            ans.add(cur);
            return;
        }
        if (open > 0) f(open - 1, close, cur + "(", ans);
        if (close > open) f(open, close - 1, cur + ")", ans);
    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        f(n, n, "", ans);
        return ans;
    }
}