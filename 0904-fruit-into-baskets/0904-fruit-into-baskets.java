class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int left=0;
        int maxlen=0;
        for(int right=0;right<fruits.length;right++){
            int incoming=fruits[right];
            map.put(incoming,map.getOrDefault(incoming,0)+1);
            while(map.size()>2){
                int outgoing=fruits[left];
                int remaining=map.get(outgoing)-1;
                if(remaining==0){
                    map.remove(outgoing);
                }
                else{
                    map.put(outgoing,remaining);
                }
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}