class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        bt(res, new ArrayList<>(), used, 0, nums);
        return res;
    }

    private void bt(List<List<Integer>> res, List<Integer> cdd, boolean[] used, int idx, int[] nums) {
        if (idx == nums.length) {
            res.add(new ArrayList<>(cdd));
            return;
        }
        for(int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            cdd.add(nums[i]);

            bt(res, cdd, used, idx + 1, nums);

            cdd.removeLast();
            used[i] = false;
        }
    }
}
