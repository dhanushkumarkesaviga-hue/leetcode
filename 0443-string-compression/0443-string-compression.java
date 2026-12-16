
class Solution {
    public int compress(char[] chars) {

        int l = 0;
        int i = 0;

        while (i < chars.length) {

            char c = chars[i];
            int count = 0;

            while (i < chars.length && chars[i] == c) {
                count++;
                i++;
            }

            chars[l++] = c;

            if (count > 1) {
                String s = String.valueOf(count);

                for (int j = 0; j < s.length(); j++) {
                    chars[l++] = s.charAt(j);
                }
            }
        }

        return l;
    }
}
