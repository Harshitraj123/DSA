class Solution {
    public int threeSumMulti(int[] arr, int target) {
        Arrays.sort(arr);
        long ans=0;
        int mod=1000000007;
        for(int i=0;i<arr.length-2;i++){
            int j=i+1;
            int k=arr.length-1;
            while(j<k){
                int sum=arr[i]+arr[j]+arr[k];
                if(sum<target){
                    j++;
                }
                else if(sum>target){
                    k--;
                }
                else{
                    if(arr[j]==arr[k]){
                        long n=k-j+1;
                        ans+=n*(n-1)/2;
                        ans=ans%mod;
                        break;
                    }
                    else{
                        int left=arr[j];
                        int right=arr[k];
                        long leftcount=0;
                        long rightcount=0;
                        while(j<=k && arr[j]==left){
                            leftcount++;
                            j++;
                        }
                        while(j<=k && arr[k]==right){
                            rightcount++;
                            k--;
                        }
                        ans+=leftcount*rightcount;
                        ans=ans%mod;
                    }
                }
            }
        }
        return (int)ans;
    }
}