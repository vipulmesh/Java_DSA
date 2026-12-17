
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int[] result = new int[nums1.length];
        Stack<Integer> helperStack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums2.length; i++) {

            int element = nums2[i];

            // Remove all elements smaller than current element
            while (!helperStack.isEmpty() &&
                   helperStack.peek() < element) {

                map.put(helperStack.pop(), element);
            }

            helperStack.push(element);
        }

        // Remaining elements have no next greater element
        while (!helperStack.isEmpty()) {
            map.put(helperStack.pop(), -1);
        }

        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.get(nums1[i]);
        }

        return result;
    }
}
