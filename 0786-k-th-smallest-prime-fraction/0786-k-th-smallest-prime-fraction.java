class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n=arr.length;
        double low=0;
        double high=1;
        while(low<high){ 
            double mid=low+(high-low)/2;
            int count=0;
            int numerator=0;
            int denominator=1;
            int j=1;
            for(int i=0;i<n-1;i++){
                while(j<n && arr[i]>mid*arr[j]){
                    j++;
                }
                if(j==n){
                    break;
                }
                count+=n-j;
                if(arr[i]*denominator>arr[j]*numerator){
                    numerator=arr[i];
                    denominator=arr[j];
                }
            }
            if(count<k){
                low=mid;
            }
            else if(count>k){
                high=mid;
            }
            else{
                return new int[]{numerator,denominator};
            }
        }
        return new int[]{};
    }
}