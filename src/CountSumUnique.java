import java.util.Arrays;
import java.util.Scanner;

public class CountSumUnique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of steps:  ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target sum: ");
        int target = sc.nextInt();

        System.out.println(countUnique(arr, target));
    }

    public static int countUnique(int[] arr, int target) {
        Arrays.sort(arr);

        int left = 0;
        int right = arr.length - 1;
        int count = 0;

        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                count++;

                int tempLeft = arr[left];
                int tempRight = arr[right];

                // skip duplicates from left
                while (left < right && arr[left] == tempLeft) {
                    left++;
                }

                // skip duplicates from right
                while (left < right && arr[right] == tempRight) {
                    right--;
                }
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return count;
    }
}
