class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        int[] count = new int[26];
        char[] first = s.toCharArray();
        char[] second = t.toCharArray();


        for(int i = 0; i < first.length; i++) {
            count[first[i] - 'a']++;
            count[second[i] - 'a']--;
        }

        for(int i = 0; i < 26; i++) {
            if(count[i] != 0) return false;
        }

        return true;
    }
}
