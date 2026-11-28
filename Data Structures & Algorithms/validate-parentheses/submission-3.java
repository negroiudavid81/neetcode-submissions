class Solution {
    public boolean isValid(String s) {
        Stack<Character> x = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')') {
                if (x.isEmpty()){
                    return false;
                }
                if (x.pop() != '(') {
                    return false;
                }
            }
            if (s.charAt(i) == ']') {
                if (x.isEmpty()){
                    return false;
                }
                if (x.pop() != '[') {
                    return false;
                }
            }
            if (s.charAt(i) == '}') {
                if (x.isEmpty()){
                    return false;
                }
                if (x.pop() != '{') {
                    return false;
                }
            }
            char c = s.charAt(i);

        if (c == '(' || c == '{' || c == '[') {
            x.push(c);
        }
    }
    return (x.isEmpty());
}}
