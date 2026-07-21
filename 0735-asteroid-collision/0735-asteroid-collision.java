class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();

        for(int x : asteroids){
            while(!st.isEmpty() && x < 0 && st.peek() > 0 ){
                if(st.peek() < -x) st.pop();
                else if(st.peek()== -x){st.pop(); x=0; break;}
                else {x= 0;
                 break;
                 }
                }
                if(x!=0)
                st.push(x);
            }
            int n  =st.size();
            int [] ans = new int[n];
            for(int i= n-1;i>=0;i--)
            ans[i] = st.pop();
        return ans ;
        }
    }
