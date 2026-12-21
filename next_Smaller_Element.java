class Main {
    public static void main(String[] args) {
        int [] nums = new int[] 
            {3,9,4,0,2};
        Stack <Integer> stack = new Stack<>();
        int [] res = new int[nums.length];
        for(int i=0; i<res.length; i=i+1){
            res[i]=-1;
        }
        for(int i=0; i<nums.length; i=i+1){
            while(true){
                if(stack.isEmpty()){
                    stack.push(i);
                    break;
                }
                int top = stack.peek();
                if(nums[i] < nums[top]){
                    res[top]=nums[i];
                    stack.pop();
                } else{
                    stack.push(i);
                    break;   
                }
            }
        }
        for(int i=0; i<res.length; i=i+1){
            System.out.println(res[i]);
        }
    }
}
