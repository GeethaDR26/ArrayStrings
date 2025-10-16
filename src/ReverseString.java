import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        char[] arr = str.toCharArray();

        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            if (arr[left] == ' ') {
                left++;
                continue;
            }
            if (arr[right] == ' ') {
                right--;
                continue;
            }
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reverse String : " + new String(arr));

    }
}
