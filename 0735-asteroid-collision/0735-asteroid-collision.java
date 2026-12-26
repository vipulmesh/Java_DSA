class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();

        for(int ast : asteroids){
            if(ast>=0){
                st.push(ast);
            }
            else{
                //st <0 , there may be 2 cases , yaa toh directly insert krdo without check YAAA additoonal check laga kar insert kardo
                if(st.isEmpty()){
                    st.push(ast);
                }
                else if(!st.isEmpty() && st.peek()<0){
                    //same direction me jaarhe hai na ast or st.peek
                    st.push(ast);
                }
                else{
                    //1st enity -> +ve -> st.top
                    //2nd enity -> -ve -> ast
                    //collision hoga
                    boolean destroyed = false;
                    //destoryed trac rkehhga asteriod zinda hai na nhin

                    while(!st.isEmpty() && ast <0 && st.peek()>0){
                        if(st.peek()<-ast){
                            st.pop();
                            continue;
                        }
                        else if(st.peek()>-ast){
                            // ast destoryed
                            //no need to indsert 
                            destroyed =true;
                            break;
                        }
                        else{
                            //dono equal hojata hai st.peek bhi , ast bhi
                            st.pop();
                            destroyed=true;
                            break;
                        }
                    }
                    if(destroyed ==false){
                        st.push(ast);
                    }

                }
            }
        }
        //now insert the stack ele in the arry , becoz func needed it
        int [] ans = new int[st.size()];
        for(int i=st.size()-1; i>=0; i--){
            ans[i]=st.pop();
        }
        return ans;
    }
}