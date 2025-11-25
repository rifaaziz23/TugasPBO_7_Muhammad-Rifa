package TugasPBO_7_Muhammad_Rifa;

import java.util.Scanner;

class Guess {
    public int konversiBulan(String bulan) {
        bulan = bulan.toLowerCase();
        switch (bulan) {
            case "januari": return 1;
            case "februari": return 2;
            case "maret": return 3;
            case "april": return 4;
            case "mei": return 5;
            case "juni": return 6;
            case "juli": return 7;
            case "agustus": return 8;
            case "september": return 9;
            case "oktober": return 10;
            case "november": return 11;
            case "desember": return 12;
            default: return 0;
        }
    }
    
    public int calculate(int bulan, int tanggal){
        return bulan * 100 + tanggal;
    }
}

public class No3 {
    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);
       Guess g = new Guess();
       
        System.out.print("Masukkan bulan lahir: ");
        String bStr = s.nextLine();
        int bulan = g.konversiBulan(bStr);
        System.out.print("Masukkan tanggal lahir: ");
        int tanggal = s.nextInt();
        int hasil = g.calculate(bulan, tanggal);
        System.out.println("Hasil akhir = " + hasil);
    }
}
