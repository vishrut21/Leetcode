class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        Integer[] indices = new Integer[positions.length];
        for (int i = 0; i < positions.length; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> Integer.compare(positions[a], positions[b]));

        Stack<Integer> stack = new Stack<>();
        
        for(int i : indices){
            if(directions.charAt(i) == 'R'){
                stack.push(i);
            }else{
                while(!stack.isEmpty() && healths[i] > 0){
                    int top = stack.peek();

                    if(healths[top]< healths[i]){
                        healths[i]--;
                        healths[top] = 0;
                        stack.pop();
                    }else if(healths[top] > healths[i]){
                        healths[top]--;
                        healths[i] = 0;
                    }else{
                        healths[top] = 0;
                        healths[i] = 0;
                        stack.pop();
                    }
                }
            }
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0;  i< positions.length; i++){
            if(healths[i] > 0){
                res.add(healths[i]);
            }
        }

        return res;
    }
}