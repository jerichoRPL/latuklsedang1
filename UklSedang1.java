
import java.util.Scanner;

public class UklSedang1 {
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan bulat positif: ");
        int n = input.nextInt();

        // Pastikan bilangan positif
        if (n < 0) {
            System.out.println("Bilangan harus positif!");
        } else {
            long faktorial = 1;

            for (int i = 1; i <= n; i++) {
                faktorial *= i; // sama dengan faktorial = faktorial * i
            }

            System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
        }

}
}
