class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        return (s + s).indexOf(s, 1) != n;
    }
}