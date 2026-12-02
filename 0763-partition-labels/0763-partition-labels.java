class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            map.put(s.charAt(i), i);
        }
        int parStart = 0;
        int parEnd = 0;
        ArrayList<Integer> result = new ArrayList<>();
        
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            int lastIndex = map.get(c);
            parEnd = Math.max(parEnd, lastIndex);
            if(i == parEnd){
                result.add(parEnd - parStart +1);
                parStart = i+1;
            }
        }
        return result;
    }
}