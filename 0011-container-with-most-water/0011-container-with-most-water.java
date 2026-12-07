class Solution{
    public int maxArea(int[] height){
        int left = 0, right = height.length - 1;
        int max = 0;

        while(left < right){
            int width = right - left;
            int hl = height[left];
            int hr = height[right];

            int area = Math.min(hl, hr) * width;
            max = Math.max(max, area);

            if(hl < hr){
            
                left++;

            }else{
                right--;
            }
        }

        return max;
    }
}