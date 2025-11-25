package TugasPBO_7_Muhammad_Rifa;

import java.util.Scanner;

public class No5 {
   static int faktorial(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        return n * faktorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        int hasil = faktorial(angka);
        System.out.println("Faktorial dari " + angka + " adalah: " + hasil);
    }
}
