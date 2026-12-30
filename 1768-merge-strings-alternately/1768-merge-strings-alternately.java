class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0;
        int j=0;
        String t="";

        while(i<word1.length()&&j<word2.length()){
            t+=word1.charAt(i);
            t+=word2.charAt(j);
            i++;
            j++;

        }
        while(j<word2.length()){
            t+=word2.charAt(j);
            j++;
        }
        while(i<word1.length()){
            t+=word1.charAt(i);
            i++;
        }
        return t;
        
    }
}