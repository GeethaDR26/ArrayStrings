import java.util.Scanner;

public class CyclicRotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in array:");
        int n = sc.nextInt();
        System.out.println("Enter the elements of array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        rotateArray(arr, n);

        System.out.println("Array after cyclic rotation:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    // Function to cyclically rotate array by one position
    public static void rotateArray(int[] arr, int n) {
        int last = arr[n - 1]; // store last element
        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1]; // shift elements to right
        }
        arr[0] = last; // place last element at first
    }
}
