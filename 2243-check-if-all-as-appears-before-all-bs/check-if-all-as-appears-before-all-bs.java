class Solution {
    public boolean checkString(String s) {
        int n = s.length();
        int c = 0;
        for(int i = 0 ; i < n ; i++){
            if(s.charAt(i) == 'b' && c == 0){
                c = 1;
            }
            if(s.charAt(i) == 'a' && c == 1)
            return false;
        }
        return true;
    }
}