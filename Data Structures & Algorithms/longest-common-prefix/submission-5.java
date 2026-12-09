class Solution {

    public String longestCommonPrefix(String[] strs) {

        String check = strs[0];

        if (strs.length == 1) {
            return strs[0];
        }

        for (int i = 0; i < check.length(); i++) {

            for (int j = 1; j < strs.length; j++) {

                // Check whether current string has ended
                if (i >= strs[j].length()) {
                    return check.substring(0, i);
                }

                // Compare characters at the same position
                if (check.charAt(i) != strs[j].charAt(i)) {
                    return check.substring(0, i);
                }
            }
        }

        return check;
    }
}