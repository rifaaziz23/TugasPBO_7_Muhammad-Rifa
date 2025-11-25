package TugasPBO_7_Muhammad_Rifa;

import java.util.Scanner;

class Mahsiswa {
    String nama, NPM, kelas;
    public Mahsiswa(String nama, String NPM, String kelas){
        this.nama = nama;
        this.NPM = NPM;
        this.kelas = kelas;
    }
    
    public void tampil(){
        System.out.println("Nama : " + this.nama);
        System.out.println("NPM : " + this.NPM);
        System.out.println("Kelas : " + this.kelas);
    }
    
}

public class No7 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Nama : ");
        String nama = s.nextLine();
        System.out.print("NPM : ");
        String npm = s.nextLine();
        System.out.print("Kelas : ");
        String kelas = s.nextLine();
        
        Mahsiswa mhs = new Mahsiswa(nama, npm, kelas);
        
        System.out.println();
        
        mhs.tampil();
    }
}
