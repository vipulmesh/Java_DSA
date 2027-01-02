class Solution {
  static List<Integer> firstNegInt(int arr[], int k) {
    Deque<Integer> dq = new ArrayDeque<>();
    List<Integer> ans = new ArrayList<>();

    for (int i = 0; i < k; i++) {
      int element = arr[i];
      if (element < 0) {
        // relevent elment - store index of element of dq
        dq.offerLast(i);
      }
    }
    //first k element ko process krna hai
    //first window k ans store kro
    if(dq.size()==0){
        ans.add(0);
    }
    else{
        ans.add(arr[dq.peekFirst()]);
    }
    
    //step 2 process remaining elements
    for(int i=k; i<arr.length;i++){
        if(!dq.isEmpty() && dq.peekFirst() <=i-k){
            dq.pollFirst();
        }
        //add or include element - store the inddex of element in the deque
        int element = arr[i];
        if(element < 0){
            dq.offerLast(i);
        }
        //find or store the elements for the current window
            if(dq.size()==0){
        ans.add(0);
    }
    else{
        ans.add(arr[dq.peekFirst()]);
    }
    
    }
    return ans;
  }
}
