class Parenthesis {
  public int longestValidParentheses(String s) {
    int maxLength = 0;

    int left = 0, right = 0;
    for (int i = 0; i < s.length(); i++) {
      if (s.charAt(i) == '(') {
        left++;
      } else {
        right++;
      }

      if (left == right) {
        maxLength = Math.max(maxLength, 2 * right);
      } else if (right > left) {
        left = right = 0;
      }
    }

    left = right = 0;
    for (int i = s.length() - 1; i >= 0; i--) {
      if (s.charAt(i) == '(') {
        left++;
      } else {
        right++;
      }

      if (left == right) {
        maxLength = Math.max(maxLength, 2 * left);
      } else if (left > right) {
        left = right = 0;
      }
    }

    return maxLength;
  }
}

public class Main {
  public static void main(String[] args) {
    Parenthesis sol = new Parenthesis();
    System.out.println(sol.longestValidParentheses("(()")); // 2
    System.out.println(sol.longestValidParentheses(")()())")); // 4
    System.out.println(sol.longestValidParentheses("")); // 0
  }
}