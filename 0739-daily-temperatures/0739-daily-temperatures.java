class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> helperStack = new Stack<>();
        int n =temperatures.length;
        int[] result = new int[n];
        
        for(int idx=n-1; idx>=0; idx--){
            //pop the ele if the top idx element is smaller than the top element
            while(!helperStack.isEmpty() && temperatures[idx]>=temperatures[helperStack.peek()]){

                helperStack.pop();
            }
            // if the stack still as elements 
            // idf the ele of top idx is greater then the curr ele
    if(!helperStack.isEmpty()){
        result[idx]=helperStack.peek()-idx;
    }
    //inserting curr idx in the stack
    helperStack.push(idx);
            
        }
    return result;
    }
}