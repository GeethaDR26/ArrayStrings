import java.util.Scanner;

public class MinMaxArray {

    public static void getMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        // Loop through array to find min and max
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }

        System.out.println("Min number: " + min);
        System.out.println("Max number: " + max);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        getMinMax(arr); // Call the method to get min and max
    }
}
