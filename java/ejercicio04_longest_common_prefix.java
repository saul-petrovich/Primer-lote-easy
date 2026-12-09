class Solution {
    public String longestCommonPrefix(String[] strs) {
        String primera = strs[0];

        for (int i = 0; i < primera.length(); i++) {
            char letra = primera.charAt(i);

            for (int k = 1; k < strs.length; k++) {
                if (i >= strs[k].length() || strs[k].charAt(i) != letra) {
                    return primera.substring(0, i);
                }
            }
        }

        return primera;
    }
}
