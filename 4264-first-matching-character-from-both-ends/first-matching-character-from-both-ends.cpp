class Solution {
public:
    int firstMatchingIndex(string s) {
        int n = s.length();
        int mini = INT_MAX;
        for(int i = 0 ; i < n ; i++){
            if(s[i] == s[n-i-1]){
                mini = min(i , mini);
            }
        }
        if(mini == INT_MAX){
            return -1;
        }
        return mini;
    }
};