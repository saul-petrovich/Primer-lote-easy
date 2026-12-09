class Solution {
    public boolean isPalindrome(int x) {
        String texto = String.valueOf(x);

        int i = 0;
        int j = texto.length() - 1;

        while (i < j) {
            if (texto.charAt(i) != texto.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}
