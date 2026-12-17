class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), result);
        return result;
    }
    private void solve(int index, int[] nums, ArrayList<Integer> tempRes, List<List<Integer>> result){
        if(index == nums.length){
            result.add(tempRes);
            return;
        }

        ArrayList<Integer> temp = new ArrayList<>(tempRes);
        temp.add(nums[index]);
        solve(index + 1, nums, temp, result);

        solve(index +1, nums, new ArrayList<>(tempRes), result);
    }
}