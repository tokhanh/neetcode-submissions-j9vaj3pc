class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> mps = new HashMap<>();
        for(int i = 0; i < numbers.length; i++) {
            int remain = target - numbers[i];
            if (mps.get(remain) != null) {
                return new int[] {mps.get(remain) + 1, i + 1 };
            }
            mps.put(numbers[i], i);
        }
        return new int[] {-1, -1};
    }
}
