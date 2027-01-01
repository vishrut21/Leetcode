class Solution {
    public int minOperations(int[] nums, int k) {
       int count = 0;
       for(int c : nums){
        if(c < k){
            count++;
        }
       }
        return count++;
    }
}