
class FirstNonRepeatingCharacterStream {

    int[] freq = new int[26];
    Deque<Character> q = new ArrayDeque<>();

    public void addChar(char ch) {

        // step1: update freq in arr or map
        freq[ch - 'a']++;

        // step2: insert in queue
        q.offer(ch);

        // step3: remove from queue, freq > 1, left to right
        while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
            q.poll();
        }
    }

    public char getFirstNonRepeating() {

        // return q ka front ka element
        if (!q.isEmpty()) {
            return q.peek();
        }
        else {
            return '#';
        }
    }
}
