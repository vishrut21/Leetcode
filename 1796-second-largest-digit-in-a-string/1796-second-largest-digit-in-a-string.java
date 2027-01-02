class Solution {
    public int secondHighest(String s) {
        s = s.replaceAll("[^0-9]", "");
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        int count = 0;
        char prev = ' ';
        for(int i = arr.length - 1; i >= 0; i--){
            if(arr[i] != prev){
                count++;
                prev = arr[i];
            }
            if(count == 2){
                return arr[i] - '0';
            }
        }
        return -1;
    }
}