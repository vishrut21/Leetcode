class Solution {
    public String decryptMessage(String s) {
        String[] tokens = s.split(" ");
        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < tokens.length; i++){
            String token = tokens[i];
            int idx = token.indexOf('#');
            String word = token.substring(0, idx);
            int key = Integer.parseInt(token.substring(idx + 1)) % 26;

            if(i > 0){
                ans.append(' ');
            }
            for(int j = 0; j < word.length(); j++){
                char c = word.charAt(j);
                char shifted = (char) ('a' + (c - 'a' - key + 26) % 26);
                ans.append(shifted);
            }
        }

        return ans.toString();  
    }
}