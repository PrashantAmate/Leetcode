class Solution {
    public boolean checkInclusion(String s1, String s2) {
    int[] f1 = new int[26], f2 = new int[26];
    int k = s1.length();

   if (k > s2.length()) return false;
   for (int i = 0; i < k; i++) {
      f1[s1.charAt(i) - 'a']++;
      f2[s2.charAt(i) - 'a']++;
        }
   for (int i = k; i < s2.length(); i++) {
    if (java.util.Arrays.equals(f1, f2)) return true;
       f2[s2.charAt(i) - 'a']++;
     f2[s2.charAt(i - k) - 'a']--;
     }  return java.util.Arrays.equals(f1, f2);
    }
}