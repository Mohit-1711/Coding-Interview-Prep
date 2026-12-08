
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long sum2 = 0;

        for (int num : nums) {
            sum2 += num;
        }

        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        long sum1 = 0;

        for (int i = 0; i < n; i++) {
            sum1 += nums[i];
            sum2 -= nums[i];

            long avg1 = sum1 / (i + 1);
            long avg2 = (n-i-1==0) ? 0 : sum2 / (n - i - 1);

            long average = Math.abs(avg1 - avg2);

            if (average < minDiff) {
                minDiff = average;
                ans = i;
            }
        }

        return ans;
    }
}
