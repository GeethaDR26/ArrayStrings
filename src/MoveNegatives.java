import java.util.*;

public class MoveNegatives {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        moveNegatives(arr);

        System.out.println("Array after moving all negative numbers to the end:");
        System.out.println(Arrays.toString(arr));
    }

    public static void moveNegatives(int[] arr) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            if (arr[left] >= 0) {
                left++;
            } else if (arr[right] < 0) {
                right--;
            } else {
                // Swap
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }
}
