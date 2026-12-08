class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        long[] suffix = new long[n];

        long sum1 = 0;
        long sum2 = 0;

        for (int i = 0; i < n; i++) {
            sum1 += nums[i];
            prefix[i] = sum1;

            sum2 += nums[n - 1 - i];
            suffix[n - 1 - i] = sum2;
        }
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            long left = prefix[i] / (i + 1);
            long right = 0;
            if (i != n - 1) {
                right = suffix[i + 1] / (n - i - 1);
            }
            long diff = Math.abs(left - right);
            if (diff < min) {
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}