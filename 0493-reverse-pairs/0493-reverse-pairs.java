class Solution {
    int c = 0;
    public int reversePairs(int[] a) {
        sort(a,0, a.length-1);
        return c;
    }
    void sort(int[] a,int l,int r){
        if(l >= r) return;
        int m = (l +r) /2;
        sort(a,l,m);
        sort(a,m + 1,r);
        int j = m +1;
        for(int i = l;i<=m;i++) {
            while(j<= r &&(long)a[i]>2L*a[j]) j++;
            c += j -m - 1;
        }
        int[] t = new int[r - l + 1];
        int i = l, k = 0;
        j = m + 1;

        while(i <= m && j <= r)
            t[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while(i <= m) t[k++] = a[i++];
        while(j <= r) t[k++] = a[j++];
        for(i = 0; i < t.length; i++) a[l + i] = t[i];
    }
}