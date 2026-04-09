class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        if (n == 0) return new int[] {};

        int[] res = new int[2 * n];
        for(int i = 0; i < n; i++) {
            res[i] = nums[i];
            res[i + n] = nums[i];
        }
        return res;
    }
}