class Solution {
    public String addBinary(String a, String b) {
        String resultado = "";
        int i = a.length() - 1;
        int j = b.length() - 1;
        int acarreo = 0;

        while (i >= 0 || j >= 0 || acarreo == 1) {
            int suma = acarreo;

            if (i >= 0) {
                suma = suma + (a.charAt(i) - '0');
                i--;
            }

            if (j >= 0) {
                suma = suma + (b.charAt(j) - '0');
                j--;
            }

            resultado = (suma % 2) + resultado;
            acarreo = suma / 2;
        }

        return resultado;
    }
}
