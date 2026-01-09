import java.util.Scanner;

public class MissingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array (n):  ");
        int n = sc.nextInt();
        int[] arr = new int[n - 1];
        System.out.println("Enter the elements of the array:  ");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(findMisssingElement(arr, n));
    }
    public static int findMisssingElement(int[] arr, int n) {
        int total = n * (n + 1) / 2;
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return total - sum;
    }
}
