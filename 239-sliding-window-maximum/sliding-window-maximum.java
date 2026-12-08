class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int ans [] = new int[n-k+1];
        Deque<Integer> dq = new ArrayDeque<>();
        int ansIndex = 0;

        //store indexes in dq not values 
        //step-1: process first k size window
        for(int i=0; i<k ; i++){
            int element = nums[i];

            //insert karne se pehle check karlo dq me right to left direction me kahin koi, aisa element toh nhi jo current element se chota ho agar h to us element ko pop karo
            //isse ye hoga k dq me current window ka maximum hamesa dq ke front me miljaega

            while(!dq.isEmpty() && nums[dq.peekLast()] < element){
                dq.pollLast();
            }
            //baaki current element ka index toh aapko insert karna hi hai
            dq.offerLast(i);
        }
        //find ans for first window
        ans[ansIndex] = nums[dq.peekFirst()];
        ansIndex++;

        //step-2: process remaining windows 
        for(int i=k ; i<nums.length; i++){

            //remove 
            while(!dq.isEmpty() && dq.peekFirst() <= i-k){
                dq.pollFirst();
            }

            //addition
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);

            //ans
            ans[ansIndex] = nums[dq.peekFirst()];
            ansIndex++;
        }
        return ans;
    }
}