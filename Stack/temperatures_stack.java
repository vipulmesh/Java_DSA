class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int [] days = new int  [temperatures.length];
        for(int i=0; i<temperatures.length; i=i+1){
            for(int j=i+1; j<temperatures.length; j= j+1){
                int currTemp =temperatures[i];

                if(temperatures[j]> currTemp){
                    //warmer day 
                    days[i]=j-i;
                    break;
                }
            }
        }
        return days;
    }
}
