class Solution {
    public boolean isValid(String s) {
        String anterior = "";

        while (!s.equals(anterior)) {
            anterior = s;
            s = s.replace("()", "");
            s = s.replace("[]", "");
            s = s.replace("{}", "");
        }

        return s.isEmpty();
    }
}
