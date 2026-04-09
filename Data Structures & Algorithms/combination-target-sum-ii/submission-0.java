class Solution {
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        bt(res, new ArrayList<>(), candidates, -1, 0, target);
        return res;
    }

    private static void bt(List<List<Integer>> res, List<Integer> cdd, int[] candidates, int idx, int currSum, int target) {
        if (currSum == target) {
            res.add(new ArrayList<>(cdd));
            return;
        }
        for(int start = idx + 1; start < candidates.length; start++) {
            if (currSum + candidates[start] > target) break;
            if (start > idx + 1 && candidates[start] == candidates[start - 1]) continue;
            cdd.add(candidates[start]);
            bt(res, cdd, candidates, start, currSum + candidates[start], target);
            cdd.removeLast();
        }
    }
}
