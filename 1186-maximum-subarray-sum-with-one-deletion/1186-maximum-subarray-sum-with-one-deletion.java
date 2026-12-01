class Solution {
    public int maximumSum(int[] arr) {
        int nodelete=arr[0];
        int onedelete=arr[0];
        int ans=arr[0];
        for(int i=1;i<arr.length;i++){
            int temp=nodelete;
            nodelete=Math.max(arr[i],arr[i]+nodelete);
            onedelete=Math.max(temp,arr[i]+onedelete);
            ans=Math.max(ans,Math.max(nodelete,onedelete));
        }
        return ans;
    }
}