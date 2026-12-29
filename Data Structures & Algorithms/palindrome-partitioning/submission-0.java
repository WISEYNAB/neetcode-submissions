class Solution {
    List<List<String>> ans;
    int n;
    public List<List<String>> partition(String s) {
        ans = new ArrayList<>();
        n = s.length();

        solve(s,new ArrayList<>(),0,1);

        return ans;
    }

    void solve(String s,List<String> temp,int i,int j){
        if(i == n){
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(j > n) return;

        if(check(s.substring(i,j))){
            temp.add(s.substring(i,j));
            solve(s,temp,j,j+1);
            temp.remove(temp.size() - 1);
        }

        solve(s,temp,i,j+1);

        return;
    }


    public boolean check(String s) {
    int i = 0;
    int j = s.length() - 1;

    while (i < j) {
        if (s.charAt(i) != s.charAt(j)) {
            return false;
        }
        i++;
        j--;
    }

    return true;
}
}

