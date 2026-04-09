class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length == 0) return false;
        Set<Integer> unique = new HashSet<>();
        for(int i = 0; i < nums.length; i++) {
            if (!unique.add(nums[i])) return true;
        }
        return false;
    }
}