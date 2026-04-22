package jawaban1;

import java.util.ArrayList;

public class Perusahaan {
    // Atribut: Daftar Karyawan
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();


    public boolean isIdExist(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) return true;
        }
        return false;
    }

    public void tambahKaryawan(Karyawan k) {
        if (!isIdExist(k.getId())) {
            daftarKaryawan.add(k);
            System.out.println("Karyawan berhasil ditambahkan.");
        } else {
            System.out.println("Gagal: ID sudah terdaftar!");
        }
    }

    public void hapusKaryawan(String id) {
        Karyawan target = cariKaryawan(id);
        if (target != null) {
            daftarKaryawan.remove(target);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) return k;
        }
        return null;
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Data karyawan masih kosong.");
        } else {
            for (Karyawan k : daftarKaryawan) {
                System.out.println(k);
            }
        }
    }
}