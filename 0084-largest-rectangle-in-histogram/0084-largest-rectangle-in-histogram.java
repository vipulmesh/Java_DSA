class Solution {
    public static void prevSmallerElement(int heights[], int prev[]){
        Stack<Integer> st = new Stack<Integer>();
        for(int i=0; i<heights.length; i++){
            int currIndex =i;
            while(!st.isEmpty() && heights[st.peek()]>=heights[currIndex]){
                st.pop();
            }
            if(st.isEmpty()){
                prev[i]=-1;
            }
            else{
                prev[i]=st.peek();
            }
            st.push(i);
        }
    }
      public static void nextSmallerElement( int heights[], int next[]){
        Stack<Integer> st = new Stack<Integer>();
        for(int i=heights.length-1; i>=0; i--){
            int n = heights.length;
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                next[i]=n;
            }
            else{
                next[i]=st.peek();
            }
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] heights) {
        int prev[] = new  int [heights.length];
        int next[] = new int [heights.length];

        prevSmallerElement(heights,prev);
        nextSmallerElement(heights,next);

        int maxArea=-1;
        for(int i=0; i<heights.length; i++){
            int height = heights[i];
            int width = next[i]-prev[i]-1;
            int area = height*width;
            maxArea= Math.max(maxArea,area);
        }
        return maxArea;

    }
}