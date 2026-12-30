class Solution {
    public String replaceDigits(String s) {
        String h = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                int j = s.charAt(i) - '0';
                h = h + (char)(s.charAt(i - 1) + j);
            } else {
                h += s.charAt(i);
            }
        }
        return h;
    }
}