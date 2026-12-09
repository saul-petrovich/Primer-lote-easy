class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int llevada = 1;

        for (int i = n - 1; i >= 0; i--) {
            int suma = digits[i] + llevada;

            if (suma == 10) {
                digits[i] = 0;
                llevada = 1;
            } else {
                digits[i] = suma;
                llevada = 0;
            }
        }

        if (llevada == 1) {
            int[] resultado = new int[n + 1];
            resultado[0] = 1;
            for (int i = 0; i < n; i++) {
                resultado[i + 1] = digits[i];
            }
            return resultado;
        }

        return digits;
    }
}
