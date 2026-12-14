class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] abcIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            abcIndex[s.charAt(i) - 'a']++;
            abcIndex[t.charAt(i) - 'a']--;
        }
        for (int i = 0; i < abcIndex.length; i++) {
            if (abcIndex[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
