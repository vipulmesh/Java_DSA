class RecentCounter {
    Deque<Integer>q;
    public RecentCounter() {
        q = new ArrayDeque<>();
    }
    
    public int ping(int t) {
        //step 1 add the elemen in the quqe
        q.offer(t);
        //remove the invalid req  and retunr the size of the queue
        while(!q.isEmpty() && q.peek()<(t-3000)){
            q.poll();
        }
        return q.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */