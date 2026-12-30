class Solution {
    public int strStr(String haystack, String needle) {
        int i = 0;
        int j = needle.length();

        while (i <= haystack.length() - needle.length()) {
            String t = "";
            int k = i;

            while (k < i + j) {
                t += haystack.charAt(k);
                k++;
            }

            if (t.equals(needle)) {
                return i;
            }

            i++;
        }

        return -1;
    }
}