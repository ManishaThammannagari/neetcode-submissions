class Solution {
    public String longestCommonPrefix(String[] strs) {

        int noOfStrings = strs.length;
        int minLength = Integer.MAX_VALUE;
        String minLenStr = "";

        if (noOfStrings == 1) {
            return strs[0];
        }

        // Step 1: Find the shortest string
        for (int i = 0; i < noOfStrings; i++) {

            if (minLength > strs[i].length()) {
                minLength = strs[i].length();
                minLenStr = strs[i];
            }
        }

        if (minLength == 0) {
            return "";
        }

        // Step 2: Start with the shortest string
        String checkString = minLenStr;

        // Step 3: Compare with every string
        for (int i = 0; i < noOfStrings; i++) {

            while (!strs[i].startsWith(checkString)) {

                checkString = checkString.substring(
                    0, checkString.length() - 1
                );
            }
        }

        return checkString;
    }
}