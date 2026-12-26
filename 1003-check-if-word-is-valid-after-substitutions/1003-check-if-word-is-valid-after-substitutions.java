class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for(char ch: s.toCharArray())
        {
            if(ch=='a' || ch=='b'){
                st.push(ch);
            }
            else{
                //ch ='c'
                //mujhe stack ke top pr 2 element check krna hai 
                if(st.size()<2){
                    return false;
                }
                if(st.peek() != 'b'){
                    return false;
                }
                //if =='b'
                st.pop();
                //dusra top 'a' hona chiaye 
                 if(st.peek() != 'a'){
                    return false;
                }
                //if =='b'
                st.pop();
            }
        }
        if(st.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }
}