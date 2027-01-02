class Solution {
    public int scoresSum(int[] nums) {
        int c = 0; // total score (your original accumulator)

        for (int i = 0; i < nums.length; i++) {
            int[] freq = new int[10];
            int cur = nums[i];

            // Fix 1: use cur > 0 (not nums[i] < 0)
            while (cur > 0) {
                int rem = cur % 10;
                freq[rem]++;
                cur /= 10;
            }

            // Add d * freq[d] for digits appearing at least twice
            for (int d = 0; d < 10; d++) {
                if (freq[d] >= 2) {
                    c += d * freq[d];
                }
            }
        }

        return c;
    }
}