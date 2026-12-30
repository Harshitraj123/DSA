class Solution {
    public boolean threeFibonacciSum(int n) {
        if(n%2!=0){
            return false;
        }
        int target=n/2;
        int prev=0;
        int curr=1;
        while(curr<target){
            int next=prev+curr;
            prev=curr;
            curr=next;
        }
        return curr==target;
    }
}