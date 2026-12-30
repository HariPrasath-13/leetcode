class Solution {
    public String toLowerCase(String s) {
        String t = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 65 && s.charAt(i) <= 90) {
                t += (char)(s.charAt(i) + 32);
            } else {
                t += s.charAt(i);
            }
        }
        return t;
    }
}