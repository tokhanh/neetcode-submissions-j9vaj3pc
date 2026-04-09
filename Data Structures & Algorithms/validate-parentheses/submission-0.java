class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> mps = Map.of(
            ']', '[',  '}', '{', ')','('
        );
        Stack<Character> st = new Stack();
        for(char c : s.toCharArray()) {
            if (c == '[' || c == '(' || c == '{') {
                st.push(c);
            } else {
                if (st.isEmpty()) return false;
                if (st.pop() != mps.get(c)) return false;
            }
        }
        return st.isEmpty();
    }
}
