class Solution {
    List<String> ans;
    public List<String> generateParenthesis(int n) {
        ans = new ArrayList<>();
        solve(2*n,0,0,n,new StringBuilder());

        return ans;
    }

    void solve(int n,int op,int cl,int limit,StringBuilder temp){
        if(n == 0){
            String s = temp.toString();
            ans.add(s);
            return;
        }

        if(op > cl){
            temp.append(')');
            solve(n - 1,op,cl+1,limit,temp);
            temp.deleteCharAt(temp.length() - 1);
        }

        if(op < limit){
            temp.append('(');
            solve(n-1,op+1,cl,limit,temp);
            temp.deleteCharAt(temp.length() - 1);
        }
        

        return;
    }
}
