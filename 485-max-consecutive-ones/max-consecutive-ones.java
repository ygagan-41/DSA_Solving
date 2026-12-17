class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxcount = 0;
        int currcount = 0;
        for(int n : nums){
            if(n == 1){
                currcount++;
            }
            else{
                maxcount = Math.max(maxcount, currcount);
                currcount = 0;
            }
        }
        return maxcount>currcount ? maxcount : currcount;
    }
}