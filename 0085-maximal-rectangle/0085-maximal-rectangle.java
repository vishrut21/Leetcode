class Solution {    
    public int largestRectangleArea(int[] heights) {
        int n  = heights.length;
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;
        for(int i = 0; i<= n; i++){
            int ch = (i == n) ? 0 : heights[i];
            while (!st.isEmpty() && ch < heights[st.peek()]){
                int h = heights[st.pop()];
                int r = i;
                int l = st.isEmpty() ? -1 : st.peek();
                int w = r - l -1;
                maxArea = Math.max(maxArea, h*w);
            }
            st.push(i);
        }
        return maxArea;
    }

    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)  return 0;
           
        int maxArea = 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];

        for(char[] row : matrix){
            for (int i = 0; i < cols; i++) {
                heights[i] = (row[i] == '1') ? heights[i] + 1 : 0;
            }
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }

        return maxArea;
    }
}