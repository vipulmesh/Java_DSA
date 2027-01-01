class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        
        //edge case
        if(k>q.size()){
            return q;
        }
        // code here
        Deque<Integer> st = new ArrayDeque<>();
        int n =q.size();
        //first k elemnt ko st me insert krke wapis queue me add krege
        for(int i=1; i<=k; i++){
            int element = q.poll();
            st.push(element);
        }
        while(!st.isEmpty()){
            int element = st.peek();
            st.pop();
            q.offer(element);
        }
        for(int i=1; i<=(n-k); i++){
            int element =q.poll();
            q.offer(element);
        }
        return q;
  }
}
