class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        bt(res, new ArrayList<>(), 0, nums);
        return res;
    }

    private void bt(List<List<Integer>> res, List<Integer> candidate, int idx, int[] nums) {
        if (idx > nums.length) {
            return;
        }
        res.add(new ArrayList<>(candidate));
        for(int i = idx; i < nums.length; i++) {
            candidate.add(nums[i]);
            bt(res, candidate, i + 1, nums);
            candidate.remove(candidate.size() - 1);
        }
    }
}
