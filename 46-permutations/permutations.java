class Solution {
    List<List<Integer>> permute(int[] nums) {
        String up = "";
        for(int n : nums){
            up += (char)(n + '0');
        }

        return permutation(new ArrayList<>(), up, new ArrayList<>());
    }

    List<List<Integer>> permutation(List<Integer> p, String up, List<List<Integer>> ans){
        if(up.isEmpty()){
            ans.add(new ArrayList<>(p));
            return ans;
        }

        int e = up.charAt(0) - '0';
        for (int i = 0; i <= p.size(); i++) {
            p.add(i, e);
            permutation(p, up.substring(1), ans);
            p.remove(i);
        }

        return ans;
    }
}