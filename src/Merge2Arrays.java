import java.util.Arrays;
import java.util.Scanner;

public class Merge2Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array n1: ");
    int n1 = sc.nextInt();
    System.out.print("Enter the size of the array n2: ");
    int n2 = sc.nextInt();

   int[] a = new int[n1];
    int[] b = new int[n2];
    System.out.print("Enter the elements of the array1: ");
    for (int i = 0; i < n1; i++) {
        a[i] = sc.nextInt();
    }
    System.out.print("Enter the elements of the array2: ");
    for (int i = 0; i < n2; i++) {
        b[i] = sc.nextInt();
    }
    // Merge Arrays..
        int[] merged = new int[n1 + n2];
    for (int i = 0; i < n1; i++){
        merged[i] = a[i];
    }
    for (int i = 0; i < n2; i++){
        merged[n1 + i] = b[i];
    }
    Arrays.sort(merged);


    System.out.println("Final output.....");
    System.out.print("[");
    for (int i = 0; i < merged.length; i++){
        System.out.print(merged[i] + " ");
        if (i != merged.length - 1){
            System.out.print(",");
        }
    }
    System.out.print("]");

    }


}
