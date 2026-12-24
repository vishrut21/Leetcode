class Solution {
    static void func(int prev, int n,
                 ArrayList<StringBuilder> ans,
                 StringBuilder sb) {

    if(n == 0) {
        ans.add(new StringBuilder(sb));
        return;
    }

    if(prev == -1 || prev == 1) {
        func(0, n - 1, ans, new StringBuilder(sb).append('0'));
        func(1, n - 1, ans, new StringBuilder(sb).append('1'));
    }else{
        func(1, n - 1, ans, new StringBuilder(sb).append('1'));
        }
    }
    public List<String> validStrings(int n) {
        ArrayList<StringBuilder> ans = new ArrayList<>();
        StringBuilder sb= new StringBuilder();
        func(-1, n,ans,sb);
        ArrayList<String> result = new ArrayList<>();

        for(StringBuilder s : ans){
        result.add(s.toString());
        }
        return result;
    }
}