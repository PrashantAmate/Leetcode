class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> a[1] - b[1]);

        int m = queries.length;
        int[][] q = new int[m][2];

        for(int i = 0;i<m;i++){
            q[i][0] = queries[i];
            q[i][1] = i;
        }

        Arrays.sort(q, (a, b) ->a[0] - b[0]);
        int[] a = new int[m];
        int[] c = new int[n + 1];
        int l = 0,r = 0,s = 0;

        for(int[] v : q){
            int t = v[0];

            while(r <logs.length && logs[r][1]<= t){
                if(c[logs[r][0]]++ == 0)
                    s++;
                r++;
            }
            while(l<r && logs[l][1]<t - x){
                if(--c[logs[l][0]] == 0)
                    s--;
                l++;
            }
            a[v[1]] = n - s;
        }  return a;
    }
}
