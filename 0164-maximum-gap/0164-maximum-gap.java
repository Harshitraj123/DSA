class Solution {
    public int maximumGap(int[] nums) {
        if(nums.length<2){
            return 0;
        }
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
        }
        if(min==max){
            return 0;
        }
        int bucketsize=Math.max(1,(max-min)/(nums.length-1));
        int bucketcount=(max-min)/bucketsize+1;
        int [] bucketmin=new int[bucketcount];
        int [] bucketmax=new int[bucketcount];
        Arrays.fill(bucketmin,Integer.MAX_VALUE);
        Arrays.fill(bucketmax,Integer.MIN_VALUE);
        for(int i=0;i<nums.length;i++){
            int index=(nums[i]-min)/bucketsize;
            bucketmin[index]=Math.min(bucketmin[index],nums[i]);
            bucketmax[index]=Math.max(bucketmax[index],nums[i]);
        }
        int prev=min;
        int maxdiff=0;
        for(int i=0;i<bucketcount;i++){
            if(bucketmin[i]==Integer.MAX_VALUE){
                continue;
            }
            maxdiff=Math.max(maxdiff,bucketmin[i]-prev);
            prev=bucketmax[i];
        }
        return maxdiff;
    }
}