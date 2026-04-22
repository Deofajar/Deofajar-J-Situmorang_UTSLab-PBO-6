package jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Perusahaan perusahaan = new Perusahaan();
        Scanner scanner = new Scanner(System.in);
        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n=== Sistem Manajemen Karyawan ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi");
            System.out.println("4. Ubah Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Posisi: ");
                    String posisi = scanner.nextLine();
                    System.out.print("Masukkan Gaji: ");
                    double gaji = scanner.nextDouble();

                    // Validasi gaji tidak boleh negatif
                    if (gaji < 0) {
                        System.out.println("Gaji tidak boleh negatif!");
                    } else {
                        Karyawan karyawanBaru = new Karyawan(id, nama, posisi, gaji);
                        perusahaan.tambahKaryawan(karyawanBaru);
                    }
                    break;

                case 2:
                    System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                    String idHapus = scanner.nextLine();
                    perusahaan.hapusKaryawan(idHapus);
                    break;

                case 3:
                    System.out.print("Masukkan ID karyawan: ");
                    String idUbahPosisi = scanner.nextLine();
                    Karyawan kPosisi = perusahaan.cariKaryawan(idUbahPosisi);
                    if (kPosisi != null) {
                        System.out.print("Masukkan Posisi Baru: ");
                        String posisiBaru = scanner.nextLine();
                        kPosisi.setPosisi(posisiBaru);
                        System.out.println("Posisi berhasil diperbarui.");
                    } else {
                        System.out.println("Karyawan tidak ditemukan.");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan ID karyawan: ");
                    String idUbahGaji = scanner.nextLine();
                    Karyawan kGaji = perusahaan.cariKaryawan(idUbahGaji);
                    if (kGaji != null) {
                        System.out.print("Masukkan Gaji Baru: ");
                        double gajiBaru = scanner.nextDouble();
                        if (gajiBaru >= 0) {
                            kGaji.setGaji(gajiBaru);
                            System.out.println("Gaji berhasil diperbarui.");
                        } else {
                            System.out.println("Gaji tidak boleh negatif!");
                        }
                    } else {
                        System.out.println("Karyawan tidak ditemukan.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Daftar Karyawan ---");
                    perusahaan.tampilkanSemua();
                    break;

                case 6:
                    berjalan = false;
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        scanner.close();
    }
}