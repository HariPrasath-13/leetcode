class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        String m = "abcdefghij";
        String f = "";
        String s = "";
        String t = "";
        int i = 0;
        int fi = 0;
        int se = 0;
        int ta = 0;

        while (fi < firstWord.length()) {
            i = 0;
            while (i < m.length()) {
                if (firstWord.charAt(fi) == m.charAt(i)) {
                    f = f + i;
                    fi++;
                    break;
                }
                i++;
            }
        }

        while (se < secondWord.length()) {
            i = 0;
            while (i < m.length()) {
                if (secondWord.charAt(se) == m.charAt(i)) {
                    s = s + i;
                    se++;
                    break;
                }
                i++;
            }
        }

        while (ta < targetWord.length()) {
            i = 0;
            while (i < m.length()) {
                if (targetWord.charAt(ta) == m.charAt(i)) {
                    t = t + i;
                    ta++;
                    break;
                }
                i++;
            }
        }

        if (Integer.parseInt(f) + Integer.parseInt(s) == Integer.parseInt(t)) {
            return true;
        }
        return false;
    }
}