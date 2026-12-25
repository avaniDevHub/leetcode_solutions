import java.util.*;
//O(n), o(n)
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        int n = asteroids.length;

        for (int i = 0; i < n; i++) {
            int ast = asteroids[i];

            if (ast > 0) {
                st.push(ast);
            } else {
                while (!st.isEmpty() && st.peek() > 0 && st.peek() < Math.abs(ast)) {
                    st.pop();
                }

                if (!st.isEmpty() && st.peek() == Math.abs(ast)) {
                    st.pop();
                } else if (st.isEmpty() || st.peek() < 0) {
                    st.push(ast);
                }
            }
        }

        int[] res = new int[st.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = st.pop();
        }
        return res;
    }
}