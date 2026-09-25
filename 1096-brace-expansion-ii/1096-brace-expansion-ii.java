class Solution {
    int i = 0 ;
    public List<String> braceExpansionII(String exp) {
        Set<String>set = dfs(exp);
        List<String>ans = new ArrayList<>(set);
        Collections.sort(ans);
        return ans;
    }  Set<String> dfs(String s){
        Set<String> res = new HashSet<>();
        Set<String>cur = new HashSet<>();
        cur.add("");
        while(i<s.length() && s.charAt(i)!= '}'){
            char c = s.charAt(i);
            if(c == '{'){
                i++;
                Set<String> t = dfs(s);
                cur = merge(cur,t);
            } else if(c == ','){
                res.addAll(cur);
                cur = new HashSet<>();
                cur.add("");
            } else{
             Set<String> t = new HashSet<>();
                t.add(String.valueOf(c));
                cur = merge(cur,t);
            }i++;
        } res.addAll(cur);
        return res;
    } Set<String> merge(Set<String> a , Set<String> b){
        Set<String> r = new HashSet<>();
        for(String x :a)
        for(String y : b)
        r.add(x + y);
        return r;
    }
}