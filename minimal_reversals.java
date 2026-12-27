class Solution {
    public int countMinReversals(String s) {
        Deque<Character> st = new ArrayDeque<>();

        if (s.length() % 2 == 1) {
            return -1;
        }

        for (char ch : s.toCharArray()) {
            // Cancel matching parentheses
            if (ch == '}' && !st.isEmpty() && st.peek() == '{') {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        int open = 0;
        int close = 0;

        while (!st.isEmpty()) {
            if (st.pop() == '{') {
                open++;
            } else {
                close++;
            }
        }

        return (open + 1) / 2 + (close + 1) / 2;
    }
}
