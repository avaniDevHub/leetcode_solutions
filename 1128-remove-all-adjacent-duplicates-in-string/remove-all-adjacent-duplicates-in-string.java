class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> stack= new ArrayDeque<>();
        int n= s.length();

        for(int i=0;i<n;i++)
        {
            char ch= s.charAt(i);
            if(stack.isEmpty() || stack.peek() != ch)
            {
                stack.push(ch);

            }
            else
            {
                stack.pop();

            }

        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        // Reverse result since popping the stack yields characters in reverse order
        return result.reverse().toString();
    }
}