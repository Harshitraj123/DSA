class Solution {
    public int maxLength(List<String> arr) {
        HashSet<Character>set=new HashSet<>();
        return solve(0,arr,set);
    }
    public int solve(int index,List<String> arr,HashSet<Character>set){
        if(index==arr.size()){
            return set.size();
        }
        int pick=0;
        String str=arr.get(index);
        HashSet<Character>temp=new HashSet<>(set);
        boolean valid=true;
        for(char ch:str.toCharArray()){
            if(temp.contains(ch)){
                valid=false;
                break;
            }
            temp.add(ch);
        }
        if(valid){
            pick=solve(index+1,arr,temp);
        }
        int notPick=solve(index+1,arr,set);
        return Math.max(pick,notPick);
    }
}