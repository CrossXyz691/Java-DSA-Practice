class Solution {
    List<List<Integer>> permute(int[] nums) {
        return permutation(new ArrayList<>(), nums, 0, new ArrayList<>());
    }

    List<List<Integer>> permutation(List<Integer> p, int[] nums,int idx, List<List<Integer>> ans){
        if(idx == nums.length){
            ans.add(new ArrayList<>(p));
            return ans;
        }

        int e = nums[idx];
        for (int i = 0; i <= p.size(); i++) {
            p.add(i, e);
            permutation(p, nums, idx+1, ans);
            p.remove(i);
        }

        return ans;
    }
}