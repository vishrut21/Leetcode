class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> count = new HashMap<>();
        for(int bulb : bulbs){
            count.put(bulb, count.getOrDefault(bulb, 0) + 1);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(Map.Entry<Integer, Integer> e : count.entrySet()){
            if(e.getValue() % 2 == 1){
                ans.add(e.getKey());
            }
        }
        Collections.sort(ans);
        return ans;
    }
}