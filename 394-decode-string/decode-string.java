class Solution {
   public String decodeString(String s) {
    Deque<Integer> numStack = new ArrayDeque<>();
    Deque<String> strStack = new ArrayDeque<>();
    StringBuilder curr = new StringBuilder();
    int k = 0;

    for (char c : s.toCharArray()) {
      if (Character.isDigit(c)) {
        k = k * 10 + (c - '0');
      } else if (c == '[') {
        numStack.push(k);
        strStack.push(curr.toString());
        curr = new StringBuilder();
        k = 0;
      } else if (c == ']') {
        String prev = strStack.pop();
        curr = new StringBuilder(prev).append(curr.toString().repeat(numStack.pop()));
      } else {
        curr.append(c);
      }
    }

    return curr.toString();
}
}