
class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int w = n - k + 1;

        int[] sum = new int[w];

        int windowSum = 0;

        for (int i = 0; i < n; i++) {
            windowSum += nums[i];

            if (i >= k) {
                windowSum -= nums[i - k];
            }

            if (i >= k - 1) {
                sum[i - k + 1] = windowSum;
            }
        }

        int[] left = new int[w];
        int best = 0;

        for (int i = 0; i < w; i++) {
            if (sum[i] > sum[best]) {
                best = i;
            }
            left[i] = best;
        }

        int[] right = new int[w];
        best = w - 1;

        for (int i = w - 1; i >= 0; i--) {
            if (sum[i] >= sum[best]) {
                best = i;
            }
            right[i] = best;
        }

        int[] result = new int[3];
        int maxSum = 0;

        for (int mid = k; mid < w - k; mid++) {
            int l = left[mid - k];
            int r = right[mid + k];

            int total = sum[l] + sum[mid] + sum[r];

            if (total > maxSum) {
                maxSum = total;
                result[0] = l;
                result[1] = mid;
                result[2] = r;
            }
        }

        return result;
    }
}
