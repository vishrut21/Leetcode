class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int i = 0, j = n-1;
        int k = n-1;
        while(j-i > -1){
            if(nums[i]*nums[i] > nums[j]*nums[j]){
                res[k] = nums[i]*nums[i];
                k--;
                i++;
            }else{
                res[k] = nums[j]*nums[j];
                k--;
                j--;
            }
        }
        return res;
    }
}