// Class -> Cetakan / Blueprint Object
// Object -> Hasil jadi dari Cetakan / Class

// Mekanisme Terbentuknya Objek
// 1. Saat program membuat objek dengan keyword new, hal berikut terjadi:
// 2. Memory dialokasikan untuk objek baru.
// 3. Constructor dipanggil untuk menginisialisasi data.
// 4. Objek siap digunakan dan memiliki alamat referensi.
// 5. Variabel referensi menyimpan alamat objek tersebut.

package TugasPBO_7_Muhammad_Rifa;

// Contoh Program
class Mahasiswa {
    String nama;
    int umur;

    Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilkanInfo() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }
}

public class No1 {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa("Rifa", 20);

        m1.tampilkanInfo();
    }
}
