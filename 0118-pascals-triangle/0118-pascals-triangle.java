class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            triangle.add(generateRow(i));
        }
        return triangle;
    }
    private List<Integer> generateRow(int rowIndex){
        List<Integer> row=new ArrayList<>();
        long ans=1;
        row.add((int)ans);
        for(int i=1;i<=rowIndex;i++){
            ans=ans*(rowIndex-i+1)/i;
            row.add((int)ans);
        }
        return row;
    }
}


      