import java.util.Scanner;

public class TrekkingSteps {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the no of steps:  ");
        int n = input.nextInt();
        printSequence(n, "");

    }
    static void printSequence(int n, String path) {
        if (path.length() == n) {
            System.out.println(path);
            return;
        }
        printSequence(n, path + "A");
        printSequence(n, path + "D");
    }
}
