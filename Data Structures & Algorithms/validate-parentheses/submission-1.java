class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        if(s.length()%2!=0) return false;
        for(char c:s.toCharArray())
        {
            if(c=='['||c=='('||c=='{') st.push(c);
            else if(!st.isEmpty())
            {
                char top = st.peek();
                if((top=='{' && c!='}') || (top=='[' && c!=']') || (top=='(' && c!=')')) return false;
                else st.pop();
            }
            else return false;
        }

        return st.size()==0;
    }
}
