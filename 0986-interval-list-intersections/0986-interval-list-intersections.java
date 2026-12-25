class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int [] > result=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<firstList.length && j<secondList.length){
            int [] a=firstList[i];
            int [] b=secondList[j];
            if(b[0]<=a[1] && b[1]>=a[0]){
                int start=Math.max(a[0],b[0]);
                int last=Math.min(a[1],b[1]);
                result.add(new int[] {start,last});
            }
            if(a[1]<b[1]){
                i++;
            }
            else{
                j++;
            }
        } 
        return result.toArray(new int[0][]);
    }
}