public class Palindrome {
    public static void main(String[] args) {
        for (String s : args) {
            if (isPalindrome(s)) {
                System.out.println(s);
            }
        }
    }

    public static String reverseString(String s) {
        StringBuilder r = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) r.append(s.charAt(i));
        return r.toString();
    }

    public static boolean isPalindrome(String s) {
        return s.equals(reverseString(s)); // строгое сравнение, как в задании
    }
}