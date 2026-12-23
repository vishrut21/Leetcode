class Solution {
    public int maximum69Number (int num) {
        int x = num;
        int y = 3, z =0;
        while(x!= 0){
            if(x%10 ==  6){
                z = y;
            }
             y = y*10;
             x = x/10;
        }
        return num+z;
    }
}