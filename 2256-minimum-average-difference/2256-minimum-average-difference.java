class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int i = 0; i < n; i++)
            sum += nums[i];
        long currSum = 0;
        long minDiff = Long.MAX_VALUE;
        int res = -1;

        for (int i = 0; i < n; i++) {
            sum -= nums[i];
            currSum += nums[i];
            long diff;
            if (i == n - 1) {
                diff = currSum / (i + 1);
            } else {
                diff = Math.abs((sum / (n - i - 1)) - currSum / (i + 1));
            }

            if (diff < minDiff) {
                minDiff = diff;
                res = i;
            }
            if(minDiff == 0) return res;
        }
        return res;

    }
}