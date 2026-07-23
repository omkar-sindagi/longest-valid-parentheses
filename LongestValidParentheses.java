public class LongestValidParentheses {
    public static int longestValidParentheses(String s) {
        int n = s.length();
        int[] stack = new int[n + 1];
        int top = 0;
        stack[0] = -1;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                top++;
                stack[top] = i;
            } else {
                top--;
                if (top < 0) {
                    top = 0;
                    stack[top] = i;
                } else {
                    int len = i - stack[top];
                    if (len > maxLen) maxLen = len;
                }
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println(longestValidParentheses("(()"));  
        System.out.println(longestValidParentheses(")()())")); 
        System.out.println(longestValidParentheses(""));       
    }
}