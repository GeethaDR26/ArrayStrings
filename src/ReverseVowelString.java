import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ReverseVowelString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println(reverseVowels(str));
        sc.close();

    }
    public static String reverseVowels(String str) {
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u',  'A', 'E', 'I', 'O', 'U'));

        char[] charArray = str.toCharArray();

        int left = 0;
        int right = charArray.length - 1;
        while (left < right) {
            while (left < right && !vowels.contains(charArray[left])) {
                left++;
            }
            while (left < right && !vowels.contains(charArray[right])) {
                right--;
            }
            if (left < right) {
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;
                left++;
                right--;
            }
        }
        return new String(charArray);
    }
}
