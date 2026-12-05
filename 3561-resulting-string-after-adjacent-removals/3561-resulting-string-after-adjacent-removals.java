class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
                continue;
            }
            if(st.peek() == ch+1 || st.peek() == ch-1 || (ch == 'a' && st.peek() == 'z') || (ch == 'z' && st.peek() == 'a')){
                st.pop();
                continue;
            }
            st.push(ch);
        }
        if(st.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}