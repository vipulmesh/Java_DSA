class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int open =0;
        int additions=0;
         for(char ch: s.toCharArray()){
            if(ch=='('){
                open++;
            }
            else{
                if(open >0){
                    open--;
                }
                else{
                    additions++;
                }
            }
         }
         return additions +open;
        // int counter =0;
        // for(char ch: s.toCharArray()){
        //     if(ch =='('){
        //         st.push(ch);
        //     }
        //     else if (!st.isEmpty() && st.peek() == '('){
        //         st.pop();
        //         continue;
        //     }
        //     else{
        //         counter++;
        //     }
        // }
        // return counter + st.size();

    
    }
}