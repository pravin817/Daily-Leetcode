class Solution {

    // Function used to shift the character ch by idx places
    private char shift(char ch, int idx) {
        int effectiveIdx = (idx % 26);
        char newChar = (char)(ch + effectiveIdx);
        return newChar;
    }

    public String replaceDigits(String s) {
        char[] result = s.toCharArray();

        for (int start = 1; start < s.length(); start+=2) {
            result[start] = shift(s.charAt(start-1), s.charAt(start)-'0');
        }

        return new String(result);
    }

    /*
        Anlysis:
            Time Complexity  : O(n)
            Space Complexity : O(n)
    */
}