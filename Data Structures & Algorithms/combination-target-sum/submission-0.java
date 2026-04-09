class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        bt(res, new ArrayList<>(), target, 0, nums);
        return res;
    }

    private void bt(List<List<Integer>> res, List<Integer> candidate, int remain, int start, int[] nums) {
        if (remain == 0) {
            res.add(new ArrayList<>(candidate));
            return;
        }
        for(int i = start; i < nums.length; i++) {
            if (remain - nums[i] < 0) break;
            candidate.add(nums[i]);
            bt(res, candidate, remain - nums[i], i, nums);
            candidate.remove(candidate.size() - 1);
        }
    } 
}
