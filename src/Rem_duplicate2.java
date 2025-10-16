import java.util.Scanner;

public class Rem_duplicate2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array length: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements in array: ");
        for (int i = 0; i < n; i++) arr[i] = input.nextInt();

        int num = rem_duplicate(arr);
        System.out.println("The remaining elements are: " + num);
    }

    public static int rem_duplicate(int[] arr) {
        if (arr.length == 2) return arr.length;

        int writeIndex = 2;
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] != arr[writeIndex - 2]) {
                arr[writeIndex] = arr[i];
                writeIndex++;
            }
        }
        return writeIndex;
    }
}
