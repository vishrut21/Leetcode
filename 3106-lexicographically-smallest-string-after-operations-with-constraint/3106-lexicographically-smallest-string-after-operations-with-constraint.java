class Solution {
    public String getSmallestString(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            int left = c-'a';
            int right = ('z' - c) +1;
            int mincost = Math.min(left, right);
            if(k >= mincost){
                k =k -mincost;
                sb.append('a');
            }else{
                c = (char)(c-k);
                sb.append(c);
                k = 0;
            }
        }
        return sb.toString();
    }
}