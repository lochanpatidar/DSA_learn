package Stack;
import java.util.*;
import java.util.Stack;
public class LargestRectangle {
        public static void main(String[] args) {
        int[] heights = {2, 1, 5, 6, 2, 3};
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;
        int n = heights.length;
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? 0 : heights[i];
            while (!st.isEmpty() && curr < heights[st.peek()]) {
                int height = heights[st.pop()];
                int width;
                if (st.isEmpty()) {
                    width = i;
                } else {
                    width = i - st.peek() - 1;
                }
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }
            st.push(i);
        }
        System.out.println("Maximum Area: " + maxArea);
    }
}
