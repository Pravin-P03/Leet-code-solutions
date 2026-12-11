class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>(List.of(1)));

        int i = 1;
        while(i < numRows){
            List<Integer> subarr = new ArrayList<>();

            for(int j = 0; j <= i; j++){
                int l = (j >= 1 ? ans.get(i - 1).get(j - 1) : 0);
                int r = (j < i ? ans.get(i - 1).get(j) : 0);
                subarr.add(l + r);
            }

            ans.add(subarr);
            i++;

        }

        return ans;
    }
}