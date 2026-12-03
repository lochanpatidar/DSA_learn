package Stack;
import java.util.Stack;
public class PostfixEvaluation {
        public static int evaluate(String exp) {
        Stack<Integer> st = new Stack<>();
        String[] tokens = exp.trim().split("\\s+");
        for (String token : tokens) {
            if (token.matches("-?\\d+")) {
                st.push(Integer.parseInt(token));
            } else {
                int b = st.pop();
                int a = st.pop();
                switch (token) {
                    case "+":
                        st.push(a + b);
                        break;
                    case "-":
                        st.push(a - b);
                        break;
                    case "*":
                        st.push(a * b);
                        break;
                    case "/":
                        st.push(a / b);
                        break;
                }
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String exp = "5 3 + 2 *";
        System.out.println("Answer: " + evaluate(exp));
    }
}
