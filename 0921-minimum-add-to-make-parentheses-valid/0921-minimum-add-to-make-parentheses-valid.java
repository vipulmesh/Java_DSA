class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int counter =0;
        for(char ch: s.toCharArray()){
            if(ch =='('){
                st.push(ch);
            }
            else if (!st.isEmpty() && st.peek() == '('){
                st.pop();
                continue;
            }
            else{
                counter++;
            }
        }
        return counter + st.size();
    }
}