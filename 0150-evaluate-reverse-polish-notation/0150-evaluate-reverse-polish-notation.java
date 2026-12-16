class Solution {
    public int evalRPN(String[] tokens) {
       Stack<Integer> st = new Stack<>();
       String operators ="+-*/" ;
       for(String token:tokens)//yeh for loop tokens wale arrays mese ek ek element nikal kar deta jaygea
       {
        if(operators.indexOf(token)!=-1)
        { //it means top par operator 
        int d1 =st.pop();
        int d2 =st.pop();
        int res=0;
        if(token.equals("+"))
            res=d1+d2;
        else if(token.equals("-"))
            res=d2-d1;
        else if(token.equals("*"))
            res=d1*d2;
        else if(token.equals("/"))
            res=d2/d1;
            st.push(res);
       }
       else 
        st.push(Integer.parseInt(token));
    }
    return st.peek();

    }
}