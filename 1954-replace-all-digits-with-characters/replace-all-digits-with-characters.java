class Solution {

    // Function used to shift the character ch by idx places
    private char shift(char ch, int idx) {
        int effectiveIdx = (idx % 26);
        char newChar = (char)(ch + effectiveIdx);

        return newChar;
    }

    public String replaceDigits(String s) {
        
        int length = s.length();

        StringBuilder result = new StringBuilder(length);

        for (int start = 0; start < length; start++) {

            char currentChar = s.charAt(start);

            // If the digit then update it with the shifted character
            if (Character.isDigit(currentChar)) {
                char shiftChar = shift(s.charAt(start - 1), currentChar - '0');
                result.append(shiftChar);
            } else {
                result.append(currentChar);
            }
        }

        return result.toString();
    }
}