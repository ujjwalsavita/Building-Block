// Question Link : https://leetcode.com/problems/valid-parentheses/description/


class Solution {
    public boolean isValid(String s) {

        int n = s.length();
        if((n & 1) == 1)  return false;

        Stack<Character> st = new Stack<>();


        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
            }
            else{
                if(st.isEmpty()) return false;
                // closing bracket mila hai check karna padega
                if((ch == ']' && st.peek() == '[') ||
                    (ch == '}' && st.peek() == '{') ||
                    (ch == ')' && st.peek() == '(') ){
                        st.pop();
                    }
                    else{
                        return false;
                    }

            }
        }
        

        return st.isEmpty();
    }
}