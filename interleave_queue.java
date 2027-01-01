class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        // code here
        Queue<Integer> q2 = new LinkedList<>();
        //stp 1" separte 2 halves
        int fullLength = q.size();
        int halfLength = q.size()/2;
        
        for(int i=1; i<=halfLength; i++){
            int element = q.poll();
            q2.offer(element);
        }
        //now both halv es are equal
        //q = second half
        //q2 = fisrt half
        
        //now start mixning them
        for(int i=1; i<=halfLength; i++){
            //insert 1st hlaf ka element
            q.offer(q2.poll());
            //isnert second half ka elemet 
            q.offer(q.poll());
            
        }
    }
}
