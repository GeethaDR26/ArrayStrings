import java.util.Scanner;

public class Product_except_self {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();
        System.out.print("Enter the elements of the array: ");
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }

        int[] output = productExceptSelf(arr);

        // Print output in required format
        System.out.print("[");
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i]);
            if (i != output.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        input.close();
    }

    public static int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        ans[0] = 1;
        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] * arr[i - 1];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] *= suffix;
            suffix *= arr[i];
        }
        return ans;
    }
}
