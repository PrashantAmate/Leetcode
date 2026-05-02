class Solution {
    public String multiply(String num1, String num2) {
        
        int n = num1.length();
        int m = num2.length();
        int[] arr = new int[n + m];
        
        for(int i = n - 1; i >= 0; i--){
            for(int j = m - 1; j >= 0; j--){
                
                int d1 = num1.charAt(i) - '0';
                int d2 = num2.charAt(j) - '0';
                int mul = d1 * d2;
                int sum = mul + arr[i + j + 1];

                arr[i + j + 1] = sum % 10;
                arr[i + j] += sum / 10;
            }
        }
        String ans = "";
        
        for(int x : arr){
            if(!(ans.length() == 0 && x == 0)){
                ans += x;
            }
        }    return ans.length() == 0 ? "0" : ans;
    }
}