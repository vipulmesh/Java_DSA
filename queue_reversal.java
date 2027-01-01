class Solution {
    public void reverseQueue(Queue<Integer> q) {
        
         Deque<Integer> st = new ArrayDeque<>();
    while(!q.isEmpty()){
        int element=q.peek();
        st.push(element);
        q.poll();
    }
    while(!st.isEmpty()){
        int element = st.peek();
        st.pop();
        q.offer(element);
    }
    }
}
