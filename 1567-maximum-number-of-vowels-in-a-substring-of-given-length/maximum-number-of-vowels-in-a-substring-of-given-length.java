import java.util.HashSet;
import java.util.Set;

class Solution {
    public int maxVowels(String s, int k) {
        Set<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');

        int count = 0;
        for (int i = 0; i < k; i++) {
            if (vowels.contains(s.charAt(i))) {
                count++;
            }
        }

        int maxCount = count;
        int start = 0;
        int end = k;

        while (end < s.length()) {
            if (vowels.contains(s.charAt(start))) {
                count--;
            }
            start++;

            if (vowels.contains(s.charAt(end))) {
                count++;
            }
            end++;

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}