class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        bt(res, new ArrayList<>(), new HashSet<>(), 0, nums);
        return res;
    }

    private void bt(List<List<Integer>> res, List<Integer> cdd, Set<Integer> unique, int idx, int[] nums) {
        if (idx == nums.length) {
            res.add(new ArrayList<>(cdd));
            return;
        }
        for(int i = 0; i < nums.length; i++) {
            if (idx > 0 && nums[idx] == nums[idx - 1]) continue;
            if (unique.contains(nums[i])) continue;
            unique.add(nums[i]);
            cdd.add(nums[i]);
            bt(res, cdd, unique, idx + 1, nums);
            cdd.removeLast();
            unique.remove(nums[i]);
        }
    }
}
