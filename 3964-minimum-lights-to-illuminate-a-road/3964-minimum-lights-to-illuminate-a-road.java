class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] covered = new int[n + 1];
        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                covered[left]++;
                covered[right + 1]--;
            }
        }
        int count = 0;
        int ans = 0;
        int active = 0;

        for(int i = 0; i < n; i++){
            active += covered[i];
            if(active == 0){
                count++;
                
            }else{
                ans += (count + 2) / 3;
                count = 0;
             }
        }
        ans += (count + 2) / 3;


        return ans;
    }
}