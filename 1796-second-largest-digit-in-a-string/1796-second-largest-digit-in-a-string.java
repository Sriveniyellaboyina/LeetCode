
class Solution {
    public int secondHighest(String s) {
        int max = -1, second = -1;
        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9') {
                int n = c - '0';
                if (n > max) {
                    second = max;
                    max = n;
                }
                else if (n > second && n < max) {
                    second = n;
                }
            }
        }
        return second;
    }
}
