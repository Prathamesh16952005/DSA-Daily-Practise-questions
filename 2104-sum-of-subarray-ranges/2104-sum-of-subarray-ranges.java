
class Solution {
    public long subArrayRanges(int[] nums) {

        return sumOfMax(nums) - sumOfMin(nums);
    }

    // Sum of maximum elements of all subarrays
    private long sumOfMax(int[] nums) {

        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {

            int left = i - 1;
            int right = i + 1;

            while (left >= 0 && nums[left] <= nums[i]) {
                left--;
            }

            while (right < n && nums[right] < nums[i]) {
                right++;
            }

            long leftCount = i - left;
            long rightCount = right - i;

            sum += (long) nums[i] * leftCount * rightCount;
        }

        return sum;
    }

    // Sum of minimum elements of all subarrays
    private long sumOfMin(int[] nums) {

        int n = nums.length;
        long sum = 0;

        for (int i = 0; i < n; i++) {

            int left = i - 1;
            int right = i + 1;

            while (left >= 0 && nums[left] >= nums[i]) {
                left--;
            }

            while (right < n && nums[right] > nums[i]) {
                right++;
            }

            long leftCount = i - left;
            long rightCount = right - i;

            sum += (long) nums[i] * leftCount * rightCount;
        }

        return sum;
    }
}
