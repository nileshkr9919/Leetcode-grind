class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();

        for (int L = 1; L <= n / 2; L++) {
            if (n % L != 0)
                continue;

            boolean ok = true;

            for (int i = L; i < n; i++) {
                if (s.charAt(i - L) != s.charAt(i)) {
                    ok = false;
                    break;
                }
            }

            if (ok)
                return true;
        }

        return false;
    }
}