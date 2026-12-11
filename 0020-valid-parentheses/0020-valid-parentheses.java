class Solution {

    public boolean isValid(String s) {
        int n = s.length();
        Stack<Character> oBraces = new Stack<>();
        for(int i = 0; i < n ; i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '[' || ch == '{'){
                oBraces.push(ch);
            } else{
            if(oBraces.isEmpty()) return false;
            char poped = oBraces.pop();
            if (!((ch == ')' && poped == '(') ||
                (ch == ']' && poped == '[') ||
                (ch == '}' && poped == '{'))) return false;
            }
        }
        return oBraces.isEmpty();
    }
}