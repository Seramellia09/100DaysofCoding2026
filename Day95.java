public class App {
   
    public static double tambah(double a, double b) {
        return a + b;
    }

    public static double kurang(double a, double b) {
        return a - b;
    }

    public static double kali(double a, double b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        
        if (b == 0) {
            System.out.println("Tidak bisa membagi dengan nol!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        double angka1 = 20;
        double angka2 = 5;
        System.out.println("Angka 1: " + angka1 + ", Angka 2: " + angka2);
        System.out.println("------------------------------------");
        System.out.println("Penjumlahan : " + tambah(angka1, angka2));
        System.out.println("Pengurangan : " + kurang(angka1, angka2));
        System.out.println("Perkalian   : " + kali(angka1, angka2));
        System.out.println("Pembagian   : " + bagi(angka1, angka2));
    }
}
