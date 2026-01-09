import java.util.Scanner;

public class PrimeSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of N :  ");
        int n = sc.nextInt();
        sc.close();

        System.out.println("The summation of N number of prime number is: " + summationPrime(n));

    }

    public static long summationPrime(int n) {
        if (n <= 2) return 0;
        boolean[] prime = new boolean[n];
        for (int i = 2; i < n; i++) prime[i] = true;

        for (int i = 2; i * i < n; i++) {
            if (prime[i]) {
                for (int j = i * i; j < n; j += i)
                    prime[j] = false;
            }
        }

        long sum = 0;
        for (int i = 2; i < n; i++) {
            if (prime[i]) sum += i;
        }
        return sum;
    }
}
