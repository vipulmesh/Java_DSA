// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public int findCelebrity(int [][] M , int n){
        Deque<Integer> st = new ArrayDeque<>();
        //put all individuals into the stack 
        for(int i=0; i<n; i++){
            st.push(i);
        }
        //stack elimination pattern use krugav 
        while(st.size()>=2){
            int a = st.pop();
            int b = st.pop();
            if(M[a][a]==1){
                //a knows b , a is not celb but b can be
                st.push(b);
            }
            else{
                //a does not know b
                //b not a celeb
                st.push(a);
            }
        }
        //toh abhi stack me ek solution bacha oga joh ki candidate ho skta hai 

        //celeb sab ko jaanta  hai 
        for(int i=0; i<n; i++){
            if(M[celebIndex][i]==1){
                return -1;
            }
        }
        
        // koi celeb ko nhi jaanta
        for(int i=0; i<n; i++){
            if(i!=celebIndex){
                if(M[i][celebIndex]==0){
                    return -1;
                }
            }
        }
        return celebIndex;
    }
}
