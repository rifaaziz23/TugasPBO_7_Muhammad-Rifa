package TugasPBO_7_Muhammad_Rifa;

import java.util.ArrayList;
import java.util.List;

class Civitas {
    private String nama;
    private String status;

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanData() {
        System.out.println("\nNama: " + nama + "\nStatus: " + status + "\n");
    }
}

class Dosen {
    private String nama;

    public Dosen(String nama) {
        this.nama = nama;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama + "\nStatus: Dosen (Pengajar)\n");
    }
}

class Mahasiswaa {
    private String nama;

    public Mahasiswaa(String nama) {
        this.nama = nama;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama + "\nStatus: Mahasiswa (Pelajar)\n");
    }
}

class Staff {
    private String nama;

    public Staff(String nama) {
        this.nama = nama;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama + "\nStatus: Staff (Pegawai)\n");
    }
}

class FakultasTeknik {
    private List<Object> civitasList = new ArrayList<>();

    public void buatDanTambahCivitas(String nama, String jenis) {
        Object civitas;
        switch (jenis.toLowerCase()) {
            case "civitas":
                civitas = new Civitas(nama, "Fakultas");
                break;
            case "dosen":
                civitas = new Dosen(nama);
                break;
            case "mahasiswa":
                civitas = new Mahasiswaa(nama);
                break;
            case "staff":
                civitas = new Staff(nama);
                break;
            default:
                throw new IllegalArgumentException("Jenis civitas tidak valid");
        }
        civitasList.add(civitas);
    }

    public void tampilkanSemuaCivitas() {
        System.out.println("Data Civitas Akademika Fakultas Teknik");
        for (Object c : civitasList) {
            if (c instanceof Civitas) {
                ((Civitas) c).tampilkanData();
            } else if (c instanceof Dosen) {
                ((Dosen) c).tampilkanData();
            } else if (c instanceof Mahasiswaa) {
                ((Mahasiswaa) c).tampilkanData();
            } else if (c instanceof Staff) {
                ((Staff) c).tampilkanData();
            }
        }
    }
}

public class No6 {
    public static void main(String[] args) {
        FakultasTeknik fakultas = new FakultasTeknik();
        fakultas.buatDanTambahCivitas("Fakultas Teknik", "Civitas");
        fakultas.buatDanTambahCivitas("Lalan Jaelani S.T, M.Kom", "Dosen");
        fakultas.buatDanTambahCivitas("Muhammad Rifa Maulana Aziz", "Mahasiswa");
        fakultas.buatDanTambahCivitas("Yoan", "Staff");
        fakultas.tampilkanSemuaCivitas();
    }
}
