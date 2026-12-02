class Solution {
    public String lexSmallestAfterDeletion(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            while(!stack.isEmpty() && stack.peek() > c &&freq[stack.peek() - 'a'] > 1 ){
                char removed =  stack.pop();
                freq[removed - 'a']--;
            }
            stack.push(c);
        }
        while(!stack.isEmpty() && freq[stack.peek()-'a']>1){
            char removed =  stack.pop();
            freq[removed - 'a']--;
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}