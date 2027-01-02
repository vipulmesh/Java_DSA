
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;

        int[] ans = new int[n - k + 1];
        int ansIndex = 0;

        // Step 1: Process the first window
        for (int i = 0; i < k; i++) {

            int element = nums[i];

            while (!dq.isEmpty() &&
                   nums[dq.peekLast()] < element) {
                dq.pollLast();
            }

            dq.offerLast(i);
        }

        // Store maximum of first window
        ans[ansIndex++] = nums[dq.peekFirst()];

        // Step 2: Process remaining windows
        for (int i = k; i < n; i++) {

            int element = nums[i];

            // Remove elements outside the current window
            while (!dq.isEmpty() &&
                   dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from the back
            while (!dq.isEmpty() &&
                   nums[dq.peekLast()] < element) {
                dq.pollLast();
            }

            // Add current element's index
            dq.offerLast(i);

            // Store current window maximum
            ans[ansIndex++] = nums[dq.peekFirst()];
        }

        return ans;
    }
}
