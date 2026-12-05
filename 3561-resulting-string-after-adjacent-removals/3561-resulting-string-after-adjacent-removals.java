class Solution {
    public String resultingString(String s) {
        char[] a = s.toCharArray();
        int w = 0;
        for (char c : a) {
            if (w > 0 && isConsecutive(a[w - 1], c)) {
                w--;
            } else {
                a[w++] = c;
            }
        }
        return new String(a, 0, w);
    }

    private boolean isConsecutive(char x, char y) {
        int d = Math.abs(x - y);
        return d == 1 || d == 25;
    }
}