import java.util.Scanner;

public class RemoveElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of n:");
        int n = sc.nextInt();

        System.out.println("Enter array elements:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the value of k (to remove):");
        int k = sc.nextInt();

        int len = remove(arr, k);

        System.out.println("Number of elements after removal: " + len);

        System.out.println("Array after removal:");
        for (int i = 0; i < len; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int remove(int[] arr, int k) {
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != k) {
                arr[idx] = arr[i];
                idx++;
            }
        }
        return idx; // Returns count of elements after removing all k
    }
}
