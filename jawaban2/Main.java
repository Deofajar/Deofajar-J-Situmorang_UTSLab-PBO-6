package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalKendaraan = 0;
        double totalPendapatan = 0;
        String lanjut;

        System.out.println("Welcome to ParkingChan");

        do {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk): ");
            String jenis = sc.next();
            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String mode = sc.next();

            if (mode.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int jam = sc.nextInt();
                k.hitungBiaya(jam);
            } else {
                System.out.print("Enter entry time: ");
                int masuk = sc.nextInt();
                System.out.print("Enter exit time: ");
                int keluar = sc.nextInt();
                k.hitungBiaya(masuk, keluar);
            }

            double biaya = k.getTotalBiaya();
            System.out.println("---- PARKING SUMMARY ----");
            System.out.println("Vehicle Type : " + k.getJenis());
            System.out.println("Parking Time : " + k.getDurasi() + " hour(s)");
            System.out.println("Total Fee    : Rp" + biaya);

            totalKendaraan++;
            totalPendapatan += biaya;

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = sc.next();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n==== FINAL REPORT ====");
        System.out.println("Total Vehicle Final       : " + totalKendaraan);
        System.out.println("Total Parking Fees Final  : " + totalPendapatan);
        System.out.println("Thank You.....");
    }
}