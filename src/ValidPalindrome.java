import java.util.Scanner;

public class ValidPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        boolean res = isPalindrome(str);
        if (res) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            // skip non-alphanumeric from left
            while (left < right && !Character.isLetterOrDigit(str.charAt(left))) left++;
            // skip non-alphanumeric from right
            while (left < right && !Character.isLetterOrDigit(str.charAt(right))) right--;

            if (left < right) {
                char l = Character.toLowerCase(str.charAt(left));
                char r = Character.toLowerCase(str.charAt(right));
                if (l != r) return false;
                left++;
                right--;
            }
        }
        return true;
    }
}
