import java.util.Scanner;

public class Integer_to_Equn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of K : ");
        int k =  input.nextInt();

        for (int a = 1; a <= k; a++) {
            for  (int b = a; b <= k; b++) {
                int c = k - a - b;

                if (c > 0 && b <=c) {
                    System.out.println(a + "+" + b + "+" + c);
                }
            }
        }
    }
}
