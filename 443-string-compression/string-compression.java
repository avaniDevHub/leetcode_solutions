class Solution {
    public int compress(char[] chars) {
        int index = 0;
        int i = 0;
        int n = chars.length;

        while (i < n) {
            char current_char = chars[i];
            int count = 0;

            // Find count of consecutive duplicate characters
            while (i < n && chars[i] == current_char) {
                count++;
                i++;
            }

            // Assign the char to modify the current array
            chars[index] = current_char;
            index++;

            // Write digits only if count > 1
            if (count > 1) {
                String str_count = String.valueOf(count);
                for (int j = 0; j < str_count.length(); j++) {
                    chars[index] = str_count.charAt(j);
                    index++;
                }
            }
        }

        return index;
    }
}