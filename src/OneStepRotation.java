import java.util.Scanner;

public class OneStepRotation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = input.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");

        // input from 0 index
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        // perform one rotation
        int last = arr[n - 1];
        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;

        // print rotated array
        System.out.println("Rotated array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        input.close();
    }
}
