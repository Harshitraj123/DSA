class Solution {
    public int reversePairs(int[] nums) {
        return (int) mergeSort(nums,0,nums.length-1);
    }
    public long mergeSort(int[] nums,int low,int high) {
        long count=0;
        if (low>=high) {
            return count;
        }
        int mid=low+(high-low)/2;
        count+=mergeSort(nums,low,mid);
        count+=mergeSort(nums,mid+1,high);
        count+=merge(nums,low,mid,high);
        return count;
    }
    public long merge(int[] nums,int low,int mid,int high) {
        long count = 0;
        int j = mid + 1;
        for (int i = low; i <= mid; i++) {
            while (j<=high && (long)nums[i]>2L*nums[j]){
                j++;
            }
            count+=j-(mid+1);
        }
        int[] temp=new int[high-low+1];
        int i=low;
        j=mid+1;
        int k=0;
        while (i<=mid && j<=high) {
            if(nums[i]<=nums[j]) {
                temp[k++]=nums[i++];
            } 
            else {
                temp[k++]=nums[j++];
            }
        }
        while(i<=mid) {
            temp[k++]=nums[i++];
        }
        while(j<=high) {
            temp[k++]=nums[j++];
        }
        for (int x = 0; x < temp.length; x++) {
            nums[low + x] = temp[x];
        }
        return count;
    }
}