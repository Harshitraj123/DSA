class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            int cur=asteroids[i];
            if(st.isEmpty()||cur>0){
                st.push(cur);
                continue;
            }
            while(!st.isEmpty()&&st.peek()>0&&st.peek()<Math.abs(cur)){
                st.pop();
            }
            if(!st.isEmpty()&&st.peek()==Math.abs(cur)&&st.peek()>0){
                st.pop();
                continue;
            }
            else if (st.isEmpty()||st.peek()<0){
                st.push(cur);
            }
        }
        int[]ans=new int[st.size()];
        for(int i=0;i<st.size();i++){
            ans[i]=st.get(i);
        }
        return ans;
    }
}