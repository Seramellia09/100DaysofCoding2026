import java.util.Scanner;
public class App {
    static void cetak(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int angka = in.nextInt();

        cetak(angka);
    }
}
