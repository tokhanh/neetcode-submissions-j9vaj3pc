class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] ls = s.toCharArray(); Arrays.sort(ls);
        char[] ts = t.toCharArray(); Arrays.sort(ts);

        for(int i = 0; i < s.length(); i++) {
            if (ls[i] != ts[i]) return false;
        }

        return true;
    }
}
