class Solution {

    int[] vals = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
    String[] chars = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

    public String intToRoman(int num) {
        StringBuilder ans = new StringBuilder();
        int i = 0;
        while (num > 0) {
            while (vals[i] <= num) {
                ans.append(chars[i]);
                num -= vals[i];
            }
            i++;
        }
        return new String(ans);
    }
}