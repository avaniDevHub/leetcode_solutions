class Solution {
    public boolean closeStrings(String word1, String word2) {
        //Optimal — Fixed-Size Arrays + Bitmask ($O(n)$ Time, $O(1)$ Space)

        if (word1.length() != word2.length()) return false;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        int mask1 = 0;
        int mask2 = 0;

        for (int i = 0; i < word1.length(); i++) {
            int idx1 = word1.charAt(i) - 'a';
            int idx2 = word2.charAt(i) - 'a';
            freq1[idx1]++;
            freq2[idx2]++;
            mask1 |= (1 << idx1);
            mask2 |= (1 << idx2);
        }

        if (mask1 != mask2) return false;

        Arrays.sort(freq1);
        Arrays.sort(freq2);
        return Arrays.equals(freq1, freq2);
    }
}
