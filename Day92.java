public class App {
    public static void main(String[] args) {
        double Positif = 4.3;
        double Tengah = 4.5;
        double Negatif = -4.3;

        System.out.println("=== Angka: " + Positif + " ===");
        System.out.println("Math.ceil()  : " + Math.ceil(Positif)); 
        System.out.println("Math.floor() : " + Math.floor(Positif)); 
        System.out.println("Math.round() : " + Math.round(Positif)); 

        System.out.println("\n=== Angka: " + Tengah + " ===");
        System.out.println("Math.ceil()  : " + Math.ceil(Tengah)); 
        System.out.println("Math.floor() : " + Math.floor(Tengah));  
        System.out.println("Math.round() : " + Math.round(Tengah)); 

        System.out.println("\n=== Angka: " + Negatif + " ===");
        System.out.println("Math.ceil()  : " + Math.ceil(Negatif));  
        System.out.println("Math.floor() : " + Math.floor(Negatif));
        System.out.println("Math.round() : " + Math.round(Negatif)); 
    }
}
