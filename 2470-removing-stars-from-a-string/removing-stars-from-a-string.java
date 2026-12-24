class Solution {
    public String removeStars(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(char ch: s.toCharArray())
        {
            if(ch== '*')
            {
                if(stack.isEmpty()) continue;

                if(!stack.isEmpty())
                {
                    stack.pop();
                }
            }
            else
            {
                stack.push(ch);
            }

        }
        StringBuilder st= new StringBuilder();
        for(char ch: stack)
        {
            st.append(ch);
        }
        return st.reverse().toString();
        
    }
}