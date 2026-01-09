import java.util.*;

public class DutchFlag {
    public static void main(String[] args) {
        System.out.println("Dutch Flag Array ");
        int[] arr = {0, 2, 1, 2, 0};
   //     System.out.println(arr);
        sort012(arr);
        System.out.println("Array after sort: ");
        System.out.println(Arrays.toString(arr));
    }

    public static void sort012(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0:
                    swap(arr, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(arr, mid, high);
                    high--;
                    break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
