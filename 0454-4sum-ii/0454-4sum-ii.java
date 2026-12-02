class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int count=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                int sum1=nums1[i]+nums2[j];
                map.put(sum1,map.getOrDefault(sum1,0)+1);
            }
        }
        for(int k=0;k<nums3.length;k++){
            for(int l=0;l<nums2.length;l++){
                int sum2=nums3[k]+nums4[l];
                int needed=-sum2;
                if(map.containsKey(needed)){
                    count+=map.get(needed);
                }
            }
        }
        return count;
    }
}