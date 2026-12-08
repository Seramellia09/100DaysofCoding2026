import java.util.Scanner;

public class App {

    public static int hitungFibonacci(int n) {

        if (n <= 2) {
            return 1;
        }
        return hitungFibonacci(n - 1) + hitungFibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret (N): ");
        int n = input.nextInt();

        System.out.print("Deret Fibonacci 1 sampai " + n + ": ");
        for (int i = 1; i <= n; i++) {
            System.out.print(hitungFibonacci(i) + " ");
        }

        input.close();
    }
}
