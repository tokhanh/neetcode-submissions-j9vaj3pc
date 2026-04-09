class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1, right = 1;
        for(int pile : piles) {
            right = Math.max(pile, right);
        }
        int min = right;
        while (left <= right) {
            int curr = (left + right) / 2;
            if (time(curr, piles) <= h) {
                min = curr;
                right = curr - 1;
            } else {
                left = curr + 1;
            }
        }

        return min;

    }

    private int time(int num, int[] piles) {
        int count = 0;
        for(int p : piles) {
            count += Math.ceilDiv(p, num);
        }
        return count;
    }
}
